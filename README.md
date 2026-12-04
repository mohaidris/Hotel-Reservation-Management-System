# Hotel Reservation Management System

## 1. Project Overview

The **Hotel Reservation Management System** is a Java-based console application designed to simplify hotel operations by managing guest information, hotel rooms, reservations, payments, and financial reports.

The system uses Object-Oriented Programming (OOP), Java collections, file handling, and serialization to manage and store information locally.

## 2. Features

### Guest Management
- Register new guests.
- View all registered guests.
- Search for guests.
- Update guest information.
- Delete guest records.
- Validate guest details and prevent duplicate records.

### Room Management
- Register new hotel rooms.
- View all available room records.
- Search for rooms.
- Update room information.
- Delete room records.
- Validate room details and prevent duplicate room numbers.

### Reservation Management
- Register new reservations.
- View and search reservations.
- Update reservation details.
- Delete reservations.
- Cancel reservations.
- View reservation history.
- Filter reservations by status, guest, or room.
- Sort reservations by check-in date.
- Validate reservation dates, room capacity, availability, and overlapping bookings.

### Payment Management
- Record reservation payments.
- View and search payment records.
- Update and delete payments.
- Track partial and full payments.
- View reservation payment history and status.
- Filter payments by payment method.
- Sort payments by payment date.
- Prevent overpayments.

Supported payment methods:
- Cash
- M-Pesa
- Bank Transfer
- Card

### Financial Reporting
- Generate financial summaries.
- View revenue by payment method.
- Generate monthly revenue reports.
- View outstanding reservation balances.
- View reservation payment summaries.
- Generate individual reservation financial reports.
- Export financial reports to a text file.
- Perform system data integrity checks.

## 3. Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Data Structures:** Java Collections
- **Date Handling:** Java Date and Time API
- **Data Storage:** File Handling and Object Serialization
- **Development Environment:** Visual Studio Code
- **Version Control:** Git

## 4. Project Structure

```text
HotelReservationSystem/
│
├── HotelReservationSystem.java
│
├── data/
│   ├── guests.dat
│   ├── rooms.dat
│   ├── reservations.dat
│   └── payments.dat
│
└── reports/
    └── financial_report.txt
```

The `data` directory stores serialized guest, room, reservation, and payment records.

The `reports` directory stores exported financial reports.

These data and report files are created or populated as the application is used.

## 5. System Requirements

- Java Development Kit (JDK) installed.
- Visual Studio Code or another Java-compatible IDE.
- Windows, Linux, or macOS operating system.
- Terminal or command prompt.

## 6. Installation and Execution

### Step 1: Clone the Repository

```bash
git clone <your-repository-url>
```

### Step 2: Open the Project Folder

Navigate to the project directory:

```bash
cd HotelReservationSystem
```

### Step 3: Compile the Application

```bash
javac HotelReservationSystem.java
```

### Step 4: Run the Application

```bash
java HotelReservationSystem
```

## 7. Main Menu

When the application starts, the user is presented with the following main menu:

```text
========== HOTEL RESERVATION MANAGEMENT SYSTEM ==========

1. Guest Management
2. Room Management
3. Reservation Management
4. Payment Management
5. Reports
6. Exit

Enter your choice:
```

Select a menu option to access the corresponding system functionality.

## 8. Data Storage

The application uses Java object serialization to save records in local `.dat` files.

The stored information includes:

- Guest records
- Room records
- Reservation records
- Payment records

This allows information to remain available when the application is closed and restarted.

## 9. Validation and Data Integrity

The system incorporates validation mechanisms to improve data accuracy and consistency.

Examples include:

- Preventing duplicate guest and room records.
- Validating email addresses and phone numbers.
- Checking reservation dates and room availability.
- Preventing overlapping reservations.
- Preventing invalid payment amounts and overpayments.
- Checking relationships between guests, rooms, reservations, and payments.
- Detecting missing or inconsistent records.

## 10. Limitations

- The application uses a console-based interface.
- Data is stored locally rather than in a database.
- The system is designed for local use rather than simultaneous access by multiple users.
- Payment records are managed for tracking purposes; the application does not process actual financial transactions.

## 11. Future Improvements

Possible future enhancements include:

- Developing a graphical user interface.
- Integrating a relational database.
- Adding user authentication and access control.
- Implementing data backup and restoration.
- Adding check-in and check-out functionality.
- Supporting online payment integration.

## 12. Author
mohamed idris
idrismohammed516@gmai.com

**Project:** Hotel Reservation Management System  
**Language:** Java  
**Purpose:** Academic and practical software development project.
