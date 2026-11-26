# University Cafeteria Management System

A Java desktop application for managing a university cafeteria: students browse the menu, place orders and earn loyalty points, while staff manage orders, the menu and reports. The project ships with **two front ends** (a console app and a Swing GUI) that share one business-logic core. 

## Features

### Students
- Register and log in with a student ID
- Browse the menu (name, description, price, category, points)
- Place orders and view order history with live status
- Earn loyalty points on every order
- Redeem points for rewards:
  - Free Coffee (100 points)
  - EGP 10 discount (50 points)

### Staff
- Password-protected login and registration
- View all orders and update their status (Pending → Preparing → Ready for Pickup)
- Add new menu items
- View a report: total orders, total revenue, points awarded and points redeemed

## Tech Stack

- **Language:** Java
- **GUI:** Swing (`JFrame`, `JTabbedPane`, `JTable`, `JDialog`)
- **Concepts:** OOP, interfaces, generics, Streams API, `java.time`

## Architecture

```
src/
├── Interfaces
│   ├── User                 – id / name contract
│   ├── Authenticatable      – password check
│   ├── Orderable            – order contract (id, total, status)
│   ├── Reportable           – report generation
│   └── UserManager<T extends User> – generic register/get contract
├── Models
│   ├── UserBase (abstract)  → Student, Staff
│   ├── MenuItem, OrderItem, StudentOrder
├── Services / Managers
│   ├── StudentManager, StaffManager   (implement UserManager<T>)
│   ├── MenuManager, OrderManager
│   ├── LoyaltyManager, OrderService
│   ├── AuthenticationService, ReportService
├── Core
│   └── CafeteriaApp         – wires everything together, holds the console UI
└── UI
    ├── CafeteriaSystem      – console entry point
    ├── CafeteriaSystemGUI   – GUI entry point
    └── LoginFrame, Student/Staff LoginDialog, RegistrationDialog,
        StudentDashboardFrame, StaffDashboardFrame
```

### Design highlights
- **Generic user management:** `UserManager<T extends User>` is implemented by both `StudentManager` and `StaffManager`, avoiding duplicated registration/lookup code.
- **Shared core:** the console and GUI both operate on the same `CafeteriaApp` instance, so business logic is written once.
- **Separation of concerns:** orders, menu, loyalty, authentication and reporting each live in their own class.
- **Defensive copies:** `getAllOrders()` and `getAllMenuItems()` return copies so internal lists can't be modified from outside.

## Getting Started

### Requirements
- JDK 8 or newer

### Build

```bash
javac -d out src/*.java
```

### Run the GUI

```bash
java -cp out CafeteriaSystemGUI
```

### Run the console version

```bash
java -cp out CafeteriaSystem
```

You can also open the project in IntelliJ IDEA and run either `CafeteriaSystemGUI` or `CafeteriaSystem`.

## Default Account

| Role  | ID      | Password   |
|-------|---------|------------|
| Staff | `admin` | `admin123` |

Students register themselves from the login screen.

## Sample Menu

The app starts with 12 items across Main Course, Side, Salad, Drink and Dessert categories (for example Cheeseburger, Margherita Pizza, Greek Salad, Coffee, Chocolate Cake). Each item has a price in EGP and a points value.

## Known Limitations

- Data is stored **in memory only** and is lost when the app closes.
- Staff passwords are stored in plain text, and student login uses an ID only. This is suitable for a learning project, not production.
- In the GUI, each order contains one menu item (with quantity); the console version supports multiple items per order.
- Redeemed rewards deduct points but are not yet applied to an order total.
- The staff orders table does not auto-refresh when new student orders arrive.

## Roadmap

- [ ] Persistent storage (file or SQLite via JDBC)
- [ ] Hashed passwords (e.g. BCrypt) and student passwords
- [ ] Multi-item cart in the GUI
- [ ] Apply redeemed rewards to order totals
- [ ] Unit tests (JUnit) for loyalty and order logic
- [ ] Auto-refreshing staff order view

## Author

Built as an ITI project by **<Your Name>**.
