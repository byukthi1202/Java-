import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Main {
  static final int PORT=resolvePort();
  static final Path ROOT=Paths.get(".").toAbsolutePath().normalize();
  static final Path DATA=ROOT.resolve("data/hotel_records.txt");
  static final List<Map<String,Object>> rooms=new CopyOnWriteArrayList<>(), guests=new CopyOnWriteArrayList<>(), bookings=new CopyOnWriteArrayList<>();
  static int nextBooking=1003;
  static int resolvePort(){
    String value=System.getenv("PORT");
    if(value==null||value.isBlank())return 8765;
    try{
      int port=Integer.parseInt(value);
      if(port>=1&&port<=65535)return port;
    }catch(NumberFormatException ignored){}
    return 8765;
  }
  public static void main(String[] args)throws Exception{
    load(); HttpServer s=HttpServer.create(new InetSocketAddress(PORT),0);
    s.createContext("/api/",Main::api); s.createContext("/",Main::staticFile);
    s.setExecutor(Executors.newCachedThreadPool()); s.start();
    System.out.println("Aurelia Grand PMS running at http://localhost:"+PORT);
  }
  static void load()throws Exception{
    if(!Files.exists(DATA)){Files.createDirectories(DATA.getParent());Files.createFile(DATA);}
    for(String line:Files.readAllLines(DATA)) {String[] p=line.split(",",-1); if(p.length<2)continue;
      if(p[0].equals("ROOM")&&p.length>=4){Map<String,Object>m=obj("id",p[1].trim(),"type",p[2].trim(),"price",num(p[3]),"status","Available");rooms.add(m);}
      if(p[0].equals("GUEST")&&p.length>=5){guests.add(obj("id",p[1],"name",p[2],"phone",p[3],"email",p[4],"address",""));}
      if(p[0].equals("BOOKING")&&p.length>=7){bookings.add(obj("id",p[1],"guestId",p[2],"roomId",p[3],"checkIn",p[4],"checkOut",p[5],"status",p[6]));try{nextBooking=Math.max(nextBooking,Integer.parseInt(p[1])+1);}catch(Exception ignored){}}
    }
  }
  static void save(){try{List<String> out=new ArrayList<>(); for(var r:rooms)out.add("ROOM,"+r.get("id")+","+r.get("type")+","+r.get("price")); for(var g:guests)out.add("GUEST,"+g.get("id")+","+g.get("name")+","+g.get("phone")+","+g.get("email")); for(var b:bookings)out.add("BOOKING,"+b.get("id")+","+b.get("guestId")+","+b.get("roomId")+","+b.get("checkIn")+","+b.get("checkOut")+","+b.get("status")+",-"); Files.write(DATA,out);}catch(Exception e){e.printStackTrace();}}
  static void api(HttpExchange x)throws IOException{
    headers(x); String method=x.getRequestMethod(), path=x.getRequestURI().getPath(); String body=new String(x.getRequestBody().readAllBytes(),StandardCharsets.UTF_8);
    try{
      if(path.equals("/api/health")){send(x,200,"{\"status\":\"ok\",\"application\":\"Aurelia Grand PMS\"}");return;}
      if(method.equals("GET")&&path.equals("/api/rooms")){send(x,200,json(rooms));return;}
      if(method.equals("GET")&&path.equals("/api/guests")){send(x,200,json(guests));return;}
      if(method.equals("GET")&&path.equals("/api/bookings")){send(x,200,json(bookings));return;}
      if(method.equals("GET")&&path.equals("/api/dashboard")){long occupied=rooms.stream().filter(r->"Occupied".equals(r.get("status"))).count();send(x,200,json(obj("rooms",rooms.size(),"guests",guests.size(),"bookings",bookings.size(),"occupied",occupied,"available",rooms.size()-occupied)));return;}
      if(method.equals("POST")&&path.equals("/api/rooms")){Map<String,Object>m=obj("id",field(body,"id"),"type",field(body,"type"),"price",numberField(body,"price"),"status","Available");if(blank(m.get("id"))||blank(m.get("type")))throw new IllegalArgumentException("Room number and type are required");if(find(rooms,"id",m.get("id"))!=null)throw new IllegalArgumentException("Room already exists");rooms.add(m);save();send(x,201,json(m));return;}
      if(method.equals("POST")&&path.equals("/api/guests")){String id="GST-"+(1047+guests.size());Map<String,Object>m=obj("id",id,"name",field(body,"name"),"phone",field(body,"phone"),"email",field(body,"email"),"address",field(body,"address"));if(blank(m.get("name")))throw new IllegalArgumentException("Guest name is required");guests.add(m);save();send(x,201,json(m));return;}
      if(method.equals("POST")&&path.equals("/api/bookings")){String room=field(body,"roomId"),guest=field(body,"guestId");if(find(rooms,"id",room)==null)throw new IllegalArgumentException("Room not found");if(find(guests,"id",guest)==null)throw new IllegalArgumentException("Guest not found");Map<String,Object>m=obj("id",String.valueOf(nextBooking++),"guestId",guest,"roomId",room,"checkIn",field(body,"checkIn"),"checkOut",field(body,"checkOut"),"status","Confirmed");bookings.add(m);save();send(x,201,json(m));return;}
      if(method.equals("PATCH")&&path.matches("/api/bookings/[^/]+")){String id=path.substring(path.lastIndexOf('/')+1);Map<String,Object>b=find(bookings,"id",id);if(b==null){send(x,404,error("Booking not found"));return;}String status=field(body,"status");if(!List.of("Confirmed","Checked-in","Checked-out","Cancelled").contains(status))throw new IllegalArgumentException("Invalid booking status");b.put("status",status);save();send(x,200,json(b));return;}
      send(x,404,error("API endpoint not found"));
    }catch(IllegalArgumentException e){send(x,400,error(e.getMessage()));}catch(Exception e){e.printStackTrace();send(x,500,error("Server error"));}
  }
  static void staticFile(HttpExchange x)throws IOException{String path=URLDecoder.decode(x.getRequestURI().getPath(),StandardCharsets.UTF_8);if(path.equals("/"))path="/dashboard_aurelia_grand_pms/code.html";String mapped=path;
    Map<String,String> routes=Map.of("/dashboard","/dashboard_aurelia_grand_pms/code.html","/rooms","/room_management/code.html","/bookings","/bookings_availability/code.html","/checkin","/check_in_check_out/code.html","/billing","/billing_invoices/code.html","/guests","/guest_records/code.html","/reports","/reports_analytics/code.html","/settings","/settings/code.html","/guest-profile","/guest_profile_eleanor_vance/code.html");if(routes.containsKey(path))mapped=routes.get(path);
    Path file=ROOT.resolve("frontend"+mapped).normalize();if(!file.startsWith(ROOT.resolve("frontend"))||!Files.isRegularFile(file)){send(x,404,"Not found");return;}byte[] b=Files.readAllBytes(file);String type=mapped.endsWith(".html")?"text/html; charset=utf-8":mapped.endsWith(".css")?"text/css":mapped.endsWith(".js")?"application/javascript":mapped.endsWith(".svg")?"image/svg+xml":"application/octet-stream";x.getResponseHeaders().set("Content-Type",type);x.sendResponseHeaders(200,b.length);x.getResponseBody().write(b);x.close();}
  static void headers(HttpExchange x){x.getResponseHeaders().set("Content-Type","application/json; charset=utf-8");x.getResponseHeaders().set("Access-Control-Allow-Origin","*");x.getResponseHeaders().set("Access-Control-Allow-Headers","Content-Type");x.getResponseHeaders().set("Access-Control-Allow-Methods","GET,POST,PATCH,OPTIONS");}
  static void send(HttpExchange x,int code,String s)throws IOException{byte[]b=s.getBytes(StandardCharsets.UTF_8);x.sendResponseHeaders(code,b.length);x.getResponseBody().write(b);x.close();}
  static String error(String s){return json(obj("error",s));} static boolean blank(Object o){return o==null||o.toString().isBlank();}
  static Map<String,Object> find(List<Map<String,Object>> a,String k,Object v){return a.stream().filter(m->Objects.equals(String.valueOf(m.get(k)),String.valueOf(v))).findFirst().orElse(null);}
  static Map<String,Object> obj(Object...v){Map<String,Object>m=new LinkedHashMap<>();for(int i=0;i<v.length;i+=2)m.put(v[i].toString(),v[i+1]);return m;}
  static double num(String s){try{return Double.parseDouble(s.trim());}catch(Exception e){return 0;}}
  static String field(String b,String k){Matcher m=Pattern.compile("\\\""+Pattern.quote(k)+"\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"").matcher(b);return m.find()?m.group(1):"";}
  static double numberField(String b,String k){Matcher m=Pattern.compile("\\\""+Pattern.quote(k)+"\\\"\\s*:\\s*([0-9.]+)").matcher(b);return m.find()?num(m.group(1)):0;}
  static String json(Object o){if(o==null)return"null";if(o instanceof Number||o instanceof Boolean)return o.toString();if(o instanceof Map<?,?>m){List<String>p=new ArrayList<>();m.forEach((k,v)->p.add(json(k.toString())+":"+json(v)));return"{"+String.join(",",p)+"}";}if(o instanceof Collection<?>c){List<String>p=new ArrayList<>();for(Object v:c)p.add(json(v));return"["+String.join(",",p)+"]";}return"\""+o.toString().replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n")+"\"";}
}
