# 🎬 Movie Ticket Booking System

A simplified movie ticket booking platform (BookMyShow-style clone) built as a portfolio project.
**Version 1** focuses on a clear, easy-to-understand booking flow without complex distributed-system concerns.

> **Status:** Project proposal – submitted for approval before development begins.

---

## Table of Contents

1. [Project Goals](#1-project-goals)
2. [User Roles](#2-user-roles)
3. [Feature Scope](#3-feature-scope)
4. [User Booking Journey](#4-user-booking-journey)
5. [Database Design](#5-database-design)
6. [Theatre Setup & Bulk Seat Creation](#6-theatre-setup--bulk-seat-creation)
7. [Proposed Tech Stack](#7-proposed-tech-stack)
8. [Roadmap](#8-roadmap)
9. [Related Documents](#9-related-documents)

---

## 1. Project Goals

- Build a working end-to-end ticket booking flow: **browse → select show → pick seats → checkout → ticket**.
- Demonstrate role-based access control (Super Admin, Theatre Admin, User).
- Demonstrate relational database design with clear entity relationships.
- Keep Version 1 simple; design it so payments, analytics and refunds can be added later without rewriting the core.

**Out of scope for V1:** real payments, refunds, dashboards/analytics, feedback forms, concurrency at scale.

---

## 2. User Roles

| Role | Description | Access |
|------|-------------|--------|
| **Super Admin** (Platform Provider) | Owns and manages the platform | CRUD on **Users, Cities, Movies**; approve/block theatre partners and accounts |
| **Theatre Admin** (Theatre Partner) | Registers and manages their own theatres | CRUD on own **Theatres, Screens, Seats, Shows, Show Seats** (own data only) |
| **User** (Customer) | Books tickets | Sign up/login, search movies, book tickets, view tickets (history in V2) |
| **Public** (Guest) | Not logged in | Browse movies, shows and seat availability |

---

## 3. Feature Scope

### Super Admin
- Manage cities and movies (poster/banner images stored on a cloud platform; only the **URL** is saved in the database).
- Manage users and theatre partners; activate or block accounts.
- *V2:* analytics (number of theatres, users, platform statistics).

### Theatre Admin
- Create an account and register a theatre.
- Create screens (halls) under a theatre.
- Upload seat layout for each screen as a single **bulk JSON** request (see [Section 6](#6-theatre-setup--bulk-seat-creation)).
- Create shows (movie + screen + time + format + language + price).
- Verify tickets at the venue by ticket ID.
- *V2:* dashboard with tickets booked per screen/theatre.

### User
- Register, login, manage profile.
- Search movies and book tickets.
- Receive the ticket by e-mail and view it in the app.
- *V2:* booking/purchase history.

---

## 4. User Booking Journey

1. User opens a movie page.
2. Clicks **Book Tickets**.
3. **Popup 1:** select city.
4. **Popup 2:** select format (2D/3D/IMAX) and language.
5. Both selections act as **filters**.
6. System lists theatres that have matching shows.
7. User selects a show time.
8. User selects seats and clicks **Book**.
9. **Checkout page** shows the booking summary.
10. *(Future)* Payment window.
11. *(Future)* Payment success → booking confirmed.
12. In V1, steps 10–11 are **skipped**: clicking *Pay / Confirm* completes the flow directly.
13. Ticket is sent by e-mail and is available in the app.
14. At the theatre, staff enter the ticket ID and see ticket details, status and entry permission.
15. User enters and enjoys the movie. *(V1 has no feedback form.)*

A detailed flow with diagrams is in [`BOOKING_FLOW.md`](./BOOKING_FLOW.md).

---

## 5. Database Design

### Tables

| # | Table | Purpose |
|---|-------|---------|
| 1 | `users` | All accounts (role-based) |
| 2 | `cities` | Cities where service is available |
| 3 | `movies` | Movie catalogue |
| 4 | `theatres` | Theatres owned by Theatre Admins |
| 5 | `screens` | Halls inside a theatre |
| 6 | `seats` | Physical seats of a screen (layout) |
| 7 | `shows` | A movie scheduled on a screen at a time |
| 8 | `show_seats` | Seat availability **per show** |
| 9 | `bookings` | A user's reservation |
| 10 | `payments` | Payment record for a booking |
| 11 | `tickets` | Issued ticket (entry proof) |
| 12 | `refunds` | *V2* |

### Entity Relationships

```mermaid
erDiagram
    USERS ||--o{ THEATRES : "owns (theatre admin)"
    USERS ||--o{ BOOKINGS : makes
    CITIES ||--o{ THEATRES : contains
    THEATRES ||--o{ SCREENS : has
    SCREENS ||--o{ SEATS : has
    SCREENS ||--o{ SHOWS : hosts
    MOVIES ||--o{ SHOWS : "is screened in"
    SHOWS ||--o{ SHOW_SEATS : generates
    SEATS ||--o{ SHOW_SEATS : "mapped to"
    SHOWS ||--o{ BOOKINGS : receives
    BOOKINGS ||--o{ SHOW_SEATS : reserves
    BOOKINGS ||--o| PAYMENTS : "paid by"
    BOOKINGS ||--o| TICKETS : issues
```

### Table Definitions (summary)

**users**
| Column | Type | Notes |
|--------|------|-------|
| id | PK | |
| name, email, phone | string | email unique |
| password_hash | string | never store plain text |
| role | enum | `SUPER_ADMIN`, `THEATRE_ADMIN`, `USER` |
| status | enum | `ACTIVE`, `BLOCKED` |
| created_at | timestamp | |

**cities** – `id`, `name`, `state`, `is_active`

**movies** – `id`, `title`, `description`, `duration_min`, `genre`, `release_date`, `certificate`, `poster_url`, `banner_url`, `is_active`

**theatres** – `id`, `owner_id (FK users)`, `city_id (FK cities)`, `name`, `address`, `status (PENDING / APPROVED / BLOCKED)`

**screens** – `id`, `theatre_id (FK)`, `name`, `total_seats`

**seats** – `id`, `screen_id (FK)`, `row_label`, `seat_number`, `seat_type (REGULAR / PREMIUM / RECLINER)`  
Unique: (`screen_id`, `row_label`, `seat_number`)

**shows** – `id`, `movie_id (FK)`, `screen_id (FK)`, `start_time`, `end_time`, `format (2D / 3D / IMAX)`, `language`, `regular_price`, `premium_price`, `recliner_price`, `status`

**show_seats** – `id`, `show_id (FK)`, `seat_id (FK)`, `price`, `status (AVAILABLE / LOCKED / BOOKED)`, `locked_until`, `booking_id (FK, nullable)`  
Unique: (`show_id`, `seat_id`)

**bookings** – `id`, `user_id (FK)`, `show_id (FK)`, `total_amount`, `status (PENDING / CONFIRMED / CANCELLED / EXPIRED)`, `created_at`

**payments** – `id`, `booking_id (FK)`, `amount`, `method`, `status (SUCCESS in V1)`, `transaction_ref`, `created_at`

**tickets** – `id`, `booking_id (FK)`, `ticket_code (unique)`, `status (VALID / USED / CANCELLED)`, `issued_at`, `used_at`

**refunds (V2)** – `id`, `payment_id (FK)`, `amount`, `reason`, `status`

> A full SQL schema will be produced in the first development sprint.

---

## 6. Theatre Setup & Bulk Seat Creation

Theatre Admin flow: **Create account → Register theatre → Create screens → Upload seat layout → Create shows**.

For each screen, the seat layout is submitted as one JSON payload. The server expands it into individual rows in the `seats` table.

```json
{
  "seats_per_row": 12,
  "sections": [
    { "rows": ["A", "B", "C"], "seat_type": "REGULAR" },
    { "rows": ["D", "E", "F"], "seat_type": "PREMIUM" },
    { "rows": ["G"],           "seat_type": "RECLINER" }
  ]
}
```

**Result:** 7 rows × 12 seats = **84 seats** (A1–A12 … G1–G12).

When a show is created, the system automatically generates one `show_seats` row for every seat of that screen, priced by seat type.

---

## 7. Proposed Tech Stack

*(Suggested – open to discussion with the reviewer.)*

| Layer | Suggestion |
|-------|-----------|
| Backend | Spring Boot / java|
| Database | PostgreSQL  |
| Authentication | JWT with role-based Auth |
| Image Storage | Cloudinary / AWS S3 (store URL only) |
| E-mail | java mailsender  |
| Frontend | React *(optional for V1; API can be tested via Postman)* |
| Documentation | Markdown + Postman collection + Open api doc + java doc |

---

## 8. Roadmap

| Version | Scope |
|---------|-------|
| **V1** | Core flow: roles, CRUD, search, seat selection, booking, mock confirm, ticket, e-mail, ticket verification |
| **V2** | Fake payment gateway API, purchase history, refunds, analytics for Super Admin and Theatre Admin, seat-lock expiry job |
| **V3** | Theatre admin dashboard, real payment gateway, notifications, reviews/feedback |

---

## 9. Related Documents

| Document | Description |
|----------|-------------|
| [`API_DOCUMENTATION.md`](./API_DOCUMENTATION.md) | Complete REST API reference |
| [`BOOKING_FLOW.md`](./BOOKING_FLOW.md) | Booking → payment → ticket flow, flowcharts, and fake-payment upgrade plan |

