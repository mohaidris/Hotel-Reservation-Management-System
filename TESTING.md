# Testing Documentation – Hotel Reservation Management System

## 1. Introduction

This document describes the testing approach for the Hotel Reservation Management System.

Testing is intended to verify that the system performs its main operations correctly, validates user input, maintains data consistency, and stores records reliably.

## 2. Testing Objectives

The main objectives are to:

- Verify guest registration and management.
- Verify room registration and management.
- Test reservation creation and management.
- Verify payment processing and tracking calculations.
- Test financial report generation and export.
- Verify input validation and error handling.
- Confirm that records persist after restarting the application.
- Identify invalid or inconsistent records.

## 3. Testing Methods

### 3.1 Functional Testing

Checks whether each system module performs its intended operations.

### 3.2 Input Validation Testing

Checks how the system responds to invalid, incomplete, or duplicate input.

### 3.3 Integration Testing

Checks whether different modules work together correctly.

For example, a reservation should reference an existing guest and room.

### 3.4 Data Persistence Testing

Checks whether records remain available after the application is closed and restarted.

### 3.5 Data Integrity Testing

Checks whether the application detects missing, duplicate, or inconsistent records.

## 4. Test Cases

The following test cases describe the expected behaviour. They should be executed and their actual results recorded during testing.

### 4.1 Guest Management Tests

| Test ID | Test Description | Expected Result |
|---|---|---|
| GT01 | Register a guest with valid information | Guest is registered successfully |
| GT02 | Register a guest using an existing identification number | Duplicate registration is rejected |
| GT03 | Enter an invalid email address | Invalid email is rejected |
| GT04 | Enter an invalid phone number | Invalid phone number is rejected |
| GT05 | Search for an existing guest | Guest information is displayed |
| GT06 | Update guest information | Guest record is updated |
| GT07 | Delete a guest without active reservations | Guest record is deleted |
| GT08 | Delete a guest with a non-cancelled reservation | Deletion is prevented |

### 4.2 Room Management Tests

| Test ID | Test Description | Expected Result |
|---|---|---|
| RT01 | Register a room with valid information | Room is registered successfully |
| RT02 | Register a room with an existing room number | Duplicate room is rejected |
| RT03 | Enter an invalid room capacity | Invalid capacity is rejected |
| RT04 | Enter a negative room price | Invalid price is rejected |
| RT05 | Search for an existing room | Room information is displayed |
| RT06 | Update room information | Room record is updated |
| RT07 | Delete an unused room | Room is deleted successfully |
| RT08 | Delete a room with an active reservation | Deletion is prevented |

### 4.3 Reservation Management Tests

| Test ID | Test Description | Expected Result |
|---|---|---|
| RSV01 | Register a reservation using valid guest and room details | Reservation is created |
| RSV02 | Register a reservation for a non-existing guest | Reservation is rejected |
| RSV03 | Register a reservation for a non-existing room | Reservation is rejected |
| RSV04 | Enter a check-out date before check-in | Reservation is rejected |
| RSV05 | Reserve a room beyond its capacity | Reservation is rejected |
| RSV06 | Create an overlapping reservation for the same room | Conflicting reservation is rejected |
| RSV07 | Search for an existing reservation | Reservation details are displayed |
| RSV08 | Update an eligible reservation | Reservation is updated |
| RSV09 | Cancel an eligible reservation | Reservation status changes to cancelled |
| RSV10 | Filter reservations by status | Matching reservations are displayed |
| RSV11 | Sort reservations by check-in date | Reservations are arranged by date |
| RSV12 | View reservation history | Reservation history is displayed |

### 4.4 Payment Management Tests

| Test ID | Test Description | Expected Result |
|---|---|---|
| PT01 | Record a valid payment | Payment is saved |
| PT02 | Record a payment for a non-existing reservation | Payment is rejected |
| PT03 | Record a payment exceeding the outstanding balance | Overpayment is rejected |
| PT04 | Record a partial payment | Outstanding balance is updated |
| PT05 | Complete the reservation payment | Reservation is shown as fully paid |
| PT06 | Search for a payment | Matching payment is displayed |
| PT07 | Update an eligible payment | Payment is updated |
| PT08 | Delete an eligible payment | Payment is deleted |
| PT09 | Filter payments by payment method | Matching payments are displayed |
| PT10 | View reservation payment history | Related payments are displayed |

### 4.5 Reporting Tests

| Test ID | Test Description | Expected Result |
|---|---|---|
| RP01 | Generate financial summary | Financial summary is displayed |
| RP02 | Generate revenue by payment method | Revenue is grouped by payment method |
| RP03 | Generate monthly revenue | Revenue is grouped by month |
| RP04 | View outstanding balances | Unpaid balances are displayed |
| RP05 | Generate reservation payment summary | Payment status summary is displayed |
| RP06 | Generate individual reservation financial report | Reservation financial details are displayed |
| RP07 | Export financial report | Text report is saved to the reports directory |
| RP08 | Run data integrity check | Data consistency results are displayed |

### 4.6 Data Persistence Tests

| Test ID | Test Description | Expected Result |
|---|---|---|
| DP01 | Register a guest and restart the application | Guest record remains available |
| DP02 | Register a room and restart the application | Room record remains available |
| DP03 | Register a reservation and restart the application | Reservation remains available |
| DP04 | Record a payment and restart the application | Payment remains available |
| DP05 | Load existing data files | Stored records are restored |

## 5. Test Results Record

Use the following table to record the results after executing the test cases.

| Test ID | Actual Result | Status |
|---|---|---|
| GT01 | To be completed | Not tested |
| GT02 | To be completed | Not tested |
| RT01 | To be completed | Not tested |
| RSV01 | To be completed | Not tested |
| PT01 | To be completed | Not tested |
| RP01 | To be completed | Not tested |
| DP01 | To be completed | Not tested |

Possible test statuses:

- **Pass:** Actual behaviour matches the expected result.
- **Fail:** Actual behaviour differs from the expected result.
- **Not tested:** The test has not yet been executed.

## 6. Error Handling and Validation

The application is expected to handle common invalid operations, including:

- Incorrect data formats.
- Missing or invalid identifiers.
- Duplicate records.
- Invalid dates.
- Invalid room capacity.
- Invalid payment amounts.
- Conflicting reservations.
- Missing related records.
- File access and storage errors.

## 7. Conclusion

Testing helps establish whether the Hotel Reservation Management System meets its functional requirements and maintains consistent records.

The test cases in this document provide a basis for evaluating guest management, room management, reservations, payments, reporting, validation, and data persistence.

Actual test results should be recorded after executing each test case.