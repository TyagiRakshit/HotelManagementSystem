# 🏨 Hotel Management System

A desktop-based Hotel Management System built with **Java 17**, **JavaFX 21**, and **Gson** for JSON-based data persistence. Designed for hotel admins to manage rooms, create bookings, view guest records, and handle checkouts — all through a clean dark-themed GUI.

---

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Default Login](#default-login)
- [How to Use](#how-to-use)
- [Data Storage](#data-storage)
- [Known Limitations](#known-limitations)

---

## ✨ Features

- **Login System** — Simple admin authentication to access the dashboard
- **Dashboard** — Live stats showing total rooms, current guests, and available rooms
- **Room Management** — Add, view, and delete rooms (Standard / Deluxe / Suite)
- **Booking System** — Create bookings with customer details, room selection, and date picking
- **Billing** — Auto-calculates total cost based on room price and number of days
- **View Bookings** — Lists all active bookings with room type, customer name, and total bill
- **Checkout** — Frees up the room and removes the booking record
- **Data Persistence** — All rooms and bookings are saved to JSON files; data survives app restarts

---

## 🛠 Tech Stack

| Layer        | Technology                  |
|--------------|-----------------------------|
| Language     | Java 17                     |
| UI Framework | JavaFX 21                   |
| Styling      | JavaFX CSS (dark theme)     |
| Data Storage | JSON via Gson 2.10.1        |
| Build Tool   | Apache Maven                |

---

## 📁 Project Structure

```
HotelManagementSystem/
├── src/main/
│   ├── data/
│   │   ├── rooms.json           # Persisted room data
│   │   └── bookings.json        # Persisted booking data
│   ├── java/com/hotel/
│   │   ├── Main.java            # Application entry point
│   │   ├── model/
│   │   │   ├── Room.java        # Room entity
│   │   │   ├── Customer.java    # Customer entity
│   │   │   ├── Booking.java     # Booking entity
│   │   │   └── Bill.java        # Billing logic
│   │   ├── repository/
│   │   │   ├── RoomRepository.java     # Room data access
│   │   │   ├── BookingRepository.java  # Booking data access
│   │   │   └── FileHandler.java        # Gson read/write utility
│   │   ├── service/
│   │   │   ├── RoomService.java        # Room business logic
│   │   │   └── BookingService.java     # Booking + validation logic
│   │   ├── ui/
│   │   │   ├── LoginController.java
│   │   │   ├── DashboardController.java
│   │   │   ├── RoomController.java
│   │   │   ├── CreateBookingController.java
│   │   │   ├── ViewBookingController.java
│   │   │   └── BookingDashboardController.java
│   │   └── util/
│   │       └── AppContext.java          # Shared singleton repositories
│   └── resources/
│       ├── css/style.css               # Dark theme stylesheet
│       └── fxml/                        # UI layout files
│           ├── login.fxml
│           ├── dashboard.fxml
│           ├── room.fxml
│           ├── booking_tabs.fxml
│           ├── create_booking.fxml
│           └── view_bookings.fxml
└── pom.xml
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Apache Maven 3.6+

### Run the App

```bash
# Clone the repository
git clone <your-repo-url>
cd HotelManagementSystem

# Build and run using the JavaFX Maven plugin
mvn javafx:run
```

> **Note:** The app reads and writes `rooms.json` and `bookings.json` from `src/main/data/`. Make sure this folder exists before running. Sample data files are included in the repository.

---

## 🔐 Default Login

| Field    | Value   |
|----------|---------|
| Username | `admin` |
| Password | `admin` |

---

## 📖 How to Use

### Managing Rooms
1. Click **Rooms** in the sidebar
2. Enter a Room ID, select a type (Standard / Deluxe / Suite), and click **Add Room**
3. Price auto-fills based on type: Standard → ₹500, Deluxe → ₹1000, Suite → ₹1500
4. Use **View Rooms** to see all rooms and their availability
5. Use **Delete Room** to remove an available room (occupied rooms cannot be deleted)

### Creating a Booking
1. Click **Bookings** → **Create Booking** tab
2. Select an available room from the dropdown
3. Enter the customer's name and 10-digit phone number
4. Pick check-in and check-out dates
5. Click **Create Booking** — a bill summary will appear on success

### Viewing Bookings & Checkout
1. Click **Bookings** → **View Booking** tab
2. All active bookings are listed with total charges
3. Enter a Booking ID and click **Checkout** to complete checkout and free the room

---

## 💾 Data Storage

Data is stored as plain JSON files — no database required.

- `src/main/data/rooms.json` — stores all room records
- `src/main/data/bookings.json` — stores all active bookings

`LocalDate` fields are serialized and deserialized via a custom Gson adapter in `FileHandler.java`.

---

## ⚠️ Known Limitations

- Login credentials are hardcoded (`admin` / `admin`) — not suitable for production use
- No multi-user or role-based access control
- Customer IDs are always stored as `0` (not auto-generated)
- No search or filter functionality for bookings
- Data file paths are relative, so the app must be run from the project root directory

---

## 📄 License

This project is open-source and free to use for educational purposes.
