# Aurelia Grand – Hotel Reservation & Property Management Website

This project combines the supplied Aurelia Grand HTML/CSS frontend with a Java HTTP backend and REST API. The original visual theme and page layouts are retained.

## Requirements
- Java JDK 17 or newer (JDK 11+ may also work if it includes `jdk.httpserver`).
- A modern browser.

## Run on Windows
1. Extract this ZIP.
2. Install a JDK and ensure `java` and `javac` work in Command Prompt (`java -version`).
3. Double-click `run.bat`.
4. Open **http://localhost:8765** in Chrome or Edge.
5. Keep the command window open while using the site. Press Ctrl+C to stop it.

## Run on macOS/Linux
Run `./run.sh`, then visit http://localhost:8765.

## Deploy on Render
The included `render.yaml` configures Render to compile and start the Java server.
Render provides the `PORT` environment variable automatically; the server reads it
and falls back to port `8765` when running locally.

## API endpoints
- `GET /api/health` – server status
- `GET /api/dashboard` – summary counts
- `GET /api/rooms`, `POST /api/rooms`
- `GET /api/guests`, `POST /api/guests`
- `GET /api/bookings`, `POST /api/bookings`
- `PATCH /api/bookings/{id}` – update booking status (Confirmed, Checked-in, Checked-out, Cancelled)

Records are stored in `data/hotel_records.txt` and loaded again when the server restarts. Back up this file before replacing or clearing sample data.

## Pages
Dashboard, Room Management, Bookings & Availability, Check-in/Check-out, Billing & Invoices, Guest Records, Reports & Analytics, Settings, and Guest Profile.

## Important notes
The uploaded backend ZIP contained a starter `Main.java` hello-world/console program and a sample text data file, rather than completed Java domain/service classes. This project supplies the missing HTTP/API layer in Java and uses the supplied record file as its initial data. Guest and booking creation/listing are connected to the API. The supplied billing, reports, check-in/check-out and settings screens retain their original frontend presentation; their complete business workflows still need further API wiring before production use.

This is a local demonstration build, not a production deployment. Before public hosting, add authentication/authorization, HTTPS, stronger validation, database backups, and a production database such as MySQL or PostgreSQL.


### Room images
Room-management illustrations are bundled locally in `frontend/images/`; they do not depend on third-party image hosts or an internet connection.
