# User Guide – Hotel Reservation Management System

## 1. Introduction

This guide explains how to use the Hotel Reservation Management System. The application allows users to manage hotel guests, rooms, reservations, payments, and financial reports through a menu-driven console interface.

## 2. Starting the Application

Open the project folder in Visual Studio Code or PowerShell.

Compile the program:

```bash
javac HotelReservationSystem.java
```

Run the application:

```bash
java HotelReservationSystem
```

The main menu will appear.

## 3. Main Menu

The application provides six main options:

1. Guest Management
2. Room Management
3. Reservation Management
4. Payment Management
5. Reports
6. Exit

Enter the number corresponding to the operation you want to perform.

## 4. Guest Management

The guest management module handles guest registration and records.

Available operations include:

- **Register Guest:** Enter the guest's full name, phone number, email, and identification number.
- **View Guests:** Display all registered guests.
- **Search Guest:** Find a guest using the available search options.
- **Update Guest:** Modify existing guest information.
- **Delete Guest:** Remove a guest record, provided the guest has no non-cancelled reservations.

The system validates guest information and prevents duplicate identification numbers, email addresses, and phone numbers.

## 5. Room Management

The room management module handles hotel room records.

Available operations include:

- **Register Room:** Enter the room number, room type, capacity, price per night, and status.
- **View Rooms:** Display registered rooms.
- **Search Room:** Find a room using the available search options.
- **Update Room:** Modify room details.
- **Delete Room:** Remove a room if it does not have an active reservation.

The system validates room information and prevents duplicate room numbers.

## 6. Reservation Management

This module handles guest reservations.

Available operations include:

- **Register Reservation:** Select an existing guest and room, then enter the check-in date, check-out date, and number of guests.
- **View Reservations:** Display reservation records.
- **Search Reservation:** Find a reservation.
- **Update Reservation:** Modify reservation details.
- **Delete Reservation:** Remove an eligible reservation.
- **Cancel Reservation:** Change the reservation status to cancelled.
- **Reservation History:** View reservation history.
- **Filter Reservations:** Filter records by status, guest, or room.
- **Sort Reservations:** Arrange reservations by check-in date.

The system checks that:

- The guest exists.
- The selected room exists.
- The room is available for the requested dates.
- The number of guests does not exceed room capacity.
- Check-out dates are later than check-in dates.
- Reservations do not overlap.

## 7. Payment Management

The payment module records and manages reservation payments.

Available operations include:

- **Register Payment:** Record a payment against an existing reservation.
- **View Payments:** Display payment records.
- **Search Payment:** Search using payment or reservation details.
- **Update Payment:** Modify an existing payment.
- **Delete Payment:** Remove an eligible payment record.
- **Payment Status:** Check whether a reservation is partially paid or fully paid.
- **Payment History:** View payments associated with a reservation.
- **Filter Payments:** Filter records by payment method.
- **Sort Payments:** Arrange payments by payment date.

Supported payment methods:

1. Cash
2. M-Pesa
3. Bank Transfer
4. Card

The system tracks payment amounts and outstanding balances and prevents payments exceeding the reservation's total amount.

## 8. Reports

The reporting module provides financial information about hotel operations.

Available reports include:

- **Financial Summary:** Displays an overall financial overview.
- **Revenue by Payment Method:** Shows revenue collected through different payment methods.
- **Monthly Revenue:** Displays revenue grouped by month.
- **Outstanding Balances:** Shows unpaid reservation balances.
- **Reservation Payment Summary:** Summarizes reservation payment statuses.
- **Individual Reservation Financial Report:** Displays financial details for a selected reservation.
- **Export Financial Report:** Saves financial report information to a text file.
- **Data Integrity Check:** Checks stored records for missing, duplicate, or inconsistent information.

Exported reports are stored in the `reports` directory.

## 9. Exiting the Application

Select option **6 – Exit** from the main menu to close the application.

Stored records are saved in the application's data files and remain available when the application is started again.

## 10. Important Notes

- Enter dates using the `YYYY-MM-DD` format.
- Enter valid numerical values where requested.
- Ensure that guest and room records exist before creating reservations.
- A room cannot be reserved if it has a conflicting reservation.
- Payments must be associated with valid reservations.
- Avoid manually modifying the `.dat` files because they contain serialized application data.

## 11. Troubleshooting

| Problem | Suggested Solution |
|---|---|
| Application does not compile | Check the Java installation and source code filename. |
| Application does not start | Compile the source file before running it. |
| Guest or room cannot be found | Confirm that the record has been registered. |
| Reservation cannot be created | Check room availability, guest details, capacity, and dates. |
| Payment is rejected | Check the reservation balance and payment amount. |
| Records are missing | Confirm that the application is using the correct project directory and data files. |

