/* Connects the supplied Aurelia Grand pages to the Java REST API. */
const API='/api';
async function api(path,options={}){const r=await fetch(API+path,{headers:{'Content-Type':'application/json'},...options});const d=await r.json();if(!r.ok)throw new Error(d.error||'Request failed');return d;}
function apiToast(message){const el=document.getElementById('toast-msg'),box=document.getElementById('toast');if(el&&box){el.textContent=message;box.classList.remove('hidden');setTimeout(()=>box.classList.add('hidden'),3000);}else alert(message);}
const page=location.pathname;
if(page.includes('guest_records')){
 window.renderGuests=async function(){try{const q=(document.getElementById('guest-search')?.value||'').toLowerCase();const data=await api('/guests');const body=document.getElementById('guests-body');if(!body)return;body.innerHTML=data.filter(g=>(g.id+' '+g.name+' '+g.phone+' '+g.email).toLowerCase().includes(q)).map((g,i)=>`<tr class="hover:bg-light-surface-container-low/50"><td class="px-5 py-4 font-mono text-light-primary">${g.id}</td><td class="px-5 py-4">${g.name}</td><td class="px-5 py-4">${g.phone}<br>${g.email}</td><td class="px-5 py-4">${g.address||'—'}</td><td class="px-5 py-4">New Guest</td><td class="px-5 py-4 text-right">Saved in Java backend</td></tr>`).join('');}catch(e){apiToast(e.message)}};
 window.saveGuest=async function(e){e.preventDefault();try{await api('/guests',{method:'POST',body:JSON.stringify({name:document.getElementById('gm-name').value.trim(),phone:document.getElementById('gm-phone').value.trim(),email:document.getElementById('gm-email').value.trim(),address:document.getElementById('gm-address').value.trim()})});closeGuestModal();await renderGuests();apiToast('Guest saved to Java backend');}catch(err){apiToast(err.message)}};
 renderGuests();
}
if(page.includes('bookings_availability')){
 api('/rooms').then(rs=>{const sel=document.getElementById('bk-room-num');if(sel){sel.innerHTML=rs.map(r=>`<option value=\"#${r.id}\">#${r.id} (${r.type} · $${r.price}/night)</option>`).join('');}}).catch(()=>{});
 window.renderBookings=async function(){try{const [bs,gs,rs]=await Promise.all([api('/bookings'),api('/guests'),api('/rooms')]);const body=document.getElementById('bookings-table-body');if(!body)return;body.innerHTML=bs.map(b=>{const g=gs.find(x=>x.id===b.guestId)||{},r=rs.find(x=>x.id===b.roomId)||{};return `<tr><td class="px-5 py-4 font-mono text-light-primary">${b.id}</td><td class="px-5 py-4">${g.name||b.guestId}</td><td class="px-5 py-4">${r.type||'Room'} #${b.roomId}</td><td class="px-5 py-4">${b.checkIn} → ${b.checkOut}</td><td class="px-5 py-4">${b.status}</td><td class="px-5 py-4"><button class="text-light-error" onclick="apiCancelBooking('${b.id}')">Cancel</button></td></tr>`}).join('');}catch(e){apiToast(e.message)}};
 window.apiCancelBooking=async id=>{try{await api('/bookings/'+id,{method:'PATCH',body:JSON.stringify({status:'Cancelled'})});renderBookings();apiToast('Booking cancelled');}catch(e){apiToast(e.message)}};
 window.createBooking=async function(e){e.preventDefault();try{const name=document.getElementById('bk-name').value.trim(),phone=document.getElementById('bk-phone').value.trim(),email=document.getElementById('bk-email').value.trim();const guest=await api('/guests',{method:'POST',body:JSON.stringify({name,phone,email})});const roomId=document.getElementById('bk-room-num').value.replace(/^#/,'').split(' ')[0];const booking=await api('/bookings',{method:'POST',body:JSON.stringify({guestId:guest.id,roomId,checkIn:document.getElementById('bk-checkin').value,checkOut:document.getElementById('bk-checkout').value})});closeBookingModal();await renderBookings();apiToast('Reservation '+booking.id+' saved in Java backend');}catch(err){apiToast(err.message)}};
 renderBookings();
}
if(page.includes('dashboard_aurelia')){
 api('/dashboard').then(d=>{const vals=[d.rooms,d.bookings,d.guests,d.available];document.querySelectorAll('[data-pms-stat]').forEach((el,i)=>el.textContent=vals[i]??0);}).catch(()=>{});
}
window.AureliaAPI={get:path=>api(path),post:(path,data)=>api(path,{method:'POST',body:JSON.stringify(data)})};
