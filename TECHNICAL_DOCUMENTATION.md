# Technical Documentation – Hotel Reservation Management System

## 1. Introduction

The Hotel Reservation Management System is a Java console application developed to manage hotel operations, including guest registration, room management, reservations, payments, and financial reporting.

The application follows Object-Oriented Programming principles and uses Java serialization for persistent local data storage.

## 2. System Architecture

The application uses a menu-driven architecture.

The main class, `HotelReservationSystem`, controls the application flow, handles user input, performs operations, and manages stored records.

The system is divided into the following functional modules:

1. Guest Management
2. Room Management
3. Reservation Management
4. Payment Management
5. Financial Reporting

## 3. Class Structure

The application contains five main classes.

### 3.1 Guest Class

The `Guest` class represents a hotel guest.

**Attributes:**
- `guestId` – Unique guest identifier.
- `fullName` – Guest's full name.
- `phoneNumber` – Guest's contact number.
- `email` – Guest's email address.
- `identificationNumber` – Guest's identification number.

The class implements `Serializable` to support object storage.

### 3.2 Room Class

The `Room` class represents a hotel room.

**Attributes:**
- `roomId` – Unique room identifier.
- `roomNumber` – Hotel room number.
- `roomType` – Category of the room.
- `capacity` – Maximum number of occupants.
- `pricePerNight` – Cost of the room per night.
- `status` – Current room status.

### 3.3 Reservation Class

The `Reservation` class represents a guest's room reservation.

**Attributes:**
- `reservationId` – Unique reservation identifier.
- `guestId` – Identifier of the associated guest.
- `roomId` – Identifier of the reserved room.
- `checkInDate` – Reservation check-in date.
- `checkOutDate` – Reservation check-out date.
- `numberOfGuests` – Number of guests.
- `status` – Current reservation status.

The class uses Java's `LocalDate` for date management.

### 3.4 Payment Class

The `Payment` class represents a payment made towards a reservation.

**Attributes:**
- `paymentId` – Unique payment identifier.
- `reservationId` – Associated reservation identifier.
- `paymentDate` – Date the payment was recorded.
- `amount` – Amount paid.
- `paymentMethod` – Method used to make the payment.

### 3.5 HotelReservationSystem Class

This is the main application class.

Its responsibilities include:

- Displaying application menus.
- Collecting and validating user input.
- Managing guest, room, reservation, and payment records.
- Performing searches, updates, and deletions.
- Managing file storage and retrieval.
- Generating financial reports.
- Checking system data integrity.

## 4. Object-Oriented Programming Concepts

### Encapsulation

The entity classes use private attributes to protect object data. Public methods provide controlled access to these attributes.

### Inheritance

The entity classes implement Java's `Serializable` interface to support object serialization.

### Abstraction

The application separates data representation from the operations used to manage records.

### Polymorphism

Java interface implementation and standard object-oriented mechanisms are used where applicable.

## 5. Data Structures

The application uses Java Collections to manage records in memory.

Collections are used to store and retrieve:

- Guest objects.
- Room objects.
- Reservation objects.
- Payment objects.

This makes it possible to perform searches, filtering, sorting, and record updates.

## 6. File Handling and Data Persistence

The application uses Java object serialization to store records permanently.

The data files are:

| File | Description |
|---|---|
| `data/guests.dat` | Stores guest records |
| `data/rooms.dat` | Stores room records |
| `data/reservations.dat` | Stores reservation records |
| `data/payments.dat` | Stores payment records |

Objects are serialized and written to files. When the application starts, previously stored records are loaded into memory.

The application also uses temporary-file saving and replacement to reduce the risk of incomplete data writes.

## 7. Identifier Management

The application generates unique identifiers for different records.

| Record | Identifier Format |
|---|---|
| Guest | G1001 |
| Room | R1001 |
| Reservation | RES1001 |
| Payment | PAY1001 |

The application recovers identifier sequences from stored records to reduce the possibility of generating duplicate identifiers after restarting.

## 8. Date and Time Management

The application uses Java's `LocalDate` class to handle reservation and payment dates.

Dates are entered using the ISO format:

`YYYY-MM-DD`

Date validation ensures that reservation dates are valid and that check-out dates occur after check-in dates.

The application also checks reservation overlaps to prevent conflicting room bookings.

## 9. Validation and Exception Handling

Input validation is used to improve data accuracy.

Examples include:

- Validating integer and decimal inputs.
- Checking date formats.
- Validating email addresses.
- Validating telephone numbers.
- Preventing duplicate records.
- Checking room capacity.
- Validating payment amounts.
- Preventing overpayments.
- Checking relationships between stored records.

Exception handling is used to manage invalid input and file-related errors.

## 10. Reservation and Payment Relationships

The system connects records using their unique identifiers.

- A reservation references a guest through `guestId`.
- A reservation references a room through `roomId`.
- A payment references a reservation through `reservationId`.

This allows the application to retrieve related information and maintain consistency between records.

## 11. Financial Calculations

The application uses reservation details and payment records to calculate financial information.

**Reservation cost:**

`Total Cost = Price Per Night × Number of Nights`

**Outstanding balance:**

`Outstanding Balance = Total Reservation Cost − Total Payments`

**Revenue:**

Revenue is calculated from recorded payments and can be grouped by payment method or month.

## 12. Data Integrity Checking

The application includes a data integrity checking mechanism.

It checks for:

- Missing or duplicate identifiers.
- Invalid guest and room information.
- Reservations referencing missing guests or rooms.
- Invalid reservation dates.
- Room capacity violations.
- Overlapping reservations.
- Invalid payment dates or amounts.
- Invalid payment methods.
- Payments exceeding reservation totals.

## 13. Report Export

Financial reports can be exported into a text file.

Default report location:

`reports/financial_report.txt`

This allows users to retain and review generated financial information outside the application.

## 14. Development Environment

| Component | Technology |
|---|---|
| Programming Language | Java |
| Development Environment | Visual Studio Code |
| Compiler | Java Compiler (`javac`) |
| Runtime | Java Virtual Machine (JVM) |
| Data Storage | Java Object Serialization |
| Version Control | Git |

## 15. Conclusion

The Hotel Reservation Management System demonstrates the application of Java programming concepts in developing a practical management application.

It combines object-oriented design, collections, file handling, data validation, date management, and financial calculations to provide a structured approach to hotel reservation management.