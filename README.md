# Campus Community Management System

Our QHO543 group project: a console app written in Kotlin that lets students browse and book campus community events, and lets an admin manage those events. No database, no GUI. Everything lives in memory and the starting data is hard-coded, as the brief asks.

There are two of us (Fernando and João), so we're doing Members A and B. If we finish early we'll have a go at Member C's bits too.

## Who does what

- **Fernando (Member A)** – the student side: searching events, booking, and managing reservations (Tasks 1–3).
- **João (Member B)** – the admin side: viewing, adding/editing and cancelling events (Tasks 4–6).
- **Maybe, if there's time** – registration, login and analytics (Tasks 7–9).

Our day-by-day schedule is in [DEVELOPMENT_PLAN.md](DEVELOPMENT_PLAN.md).

## What it does

**As a student you can:**
- See all events and search by title, category, organiser or date, then open one to see the full details (time, location, capacity, how many are booked, how many spaces are left, and its status).
- Book a place on an event. The app checks that the student exists, the event is open, there's room, and you haven't already booked it. Then it prints the reservation confirmation.
- See all your reservations (past, current, upcoming) and cancel the active ones for upcoming events.

**As an admin you can:**
- View events: all, upcoming, completed or cancelled.
- Add a new event or edit an existing one. Cancelling isn't done here, on purpose.
- Cancel an upcoming event. It stops accepting bookings and every active reservation on it flips to *Event Cancelled*.

Events are shown as **Upcoming**, **Full**, **Completed** or **Cancelled**. Reservations are **Active**, **Completed**, **User Cancelled** or **Event Cancelled**.

Since we're a group of two, there's no login. The main menu just asks whether you're a Student or an Administrator.

## How the code is organised

We tried not to dump everything in one class. Roughly:

```
src/main/kotlin/
├── Main.kt              – entry point and main menu
├── model/               – Student, Event, Reservation + the two status enums
├── data/SeedData.kt     – the starting data from the brief, and nothing else
├── service/             – EventService, ReservationService (the actual logic)
└── ui/                  – StudentMenu, AdminMenu, shared input helpers
```

The menus only deal with printing and reading input. The rules (capacity, duplicates, cancelling, etc.) sit in the services, and the model classes keep their own data private.

## Running it

You need JDK 17+ and Kotlin (or just IntelliJ IDEA). Easiest way is to open the project in IntelliJ and run `Main.kt`.

From the terminal there are a few options:

**With Gradle** (Windows and Mac)
```
gradle run      # compile and run
gradle test     # run the tests
gradle build    # compile + test + make the jar
```

**Without Gradle, just kotlinc** (Windows and Mac)
```
mkdir out
kotlinc src/main/kotlin -include-runtime -d out/app.jar
java -jar out/app.jar
```
Use `mkdir -p out` on Mac so it doesnt complain if the folder is already there.

**Windows shortcut:** double click `run.bat` (or type `.\run.bat`) and it does the compile + run for you. It only works on Windows, Mac users should use the commands above.

## Starting data

The six students, the admin account, the six events and the fourteen reservations all come from the "QHO543 – Initial Seeded Data" document and are in `SeedData.kt`. We haven't changed any of it.

A few choices we made around it:

- **Status is stored, not worked out from today's date.** The seeded events are in October 2026, and the brief says we don't have to recalculate their initial status from the clock, so we keep the status that was given.
- **Full is worked out from capacity.** Five-a-Side Football (E002) starts as "Upcoming" but already has 4 active bookings for 4 places, so it shows as Full. If someone cancels, it goes back to Upcoming.
- **A booking takes up a place if it's Active or Completed.** User Cancelled and Event Cancelled ones don't.
- **New IDs carry on from the seed data**, so the next reservation is R015 and the next event is E007.
- Anything changed while the app is running is lost when it closes. That's expected.

## Git

- `main` – the stable version we hand in.
- `uat` – where we merge and test things together.
- `feature/member-a-student` and `feature/member-b-admin` – our own working branches.

We commit little and often, and merge into `uat` once the other person has had a look.
