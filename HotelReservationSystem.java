
import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Guest implements Serializable {
    private static final long serialVersionUID = 1L;

    private String guestId, fullName, phoneNumber, email, identificationNumber;

    public Guest(String guestId, String fullName, String phoneNumber,
                 String email, String identificationNumber) {
        this.guestId = guestId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.identificationNumber = identificationNumber;
    }

    public String getGuestId() { return guestId; }
    public String getFullName() { return fullName; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    public String getIdentificationNumber() { return identificationNumber; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setEmail(String email) { this.email = email; }
    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }
}

class Room implements Serializable {
    private static final long serialVersionUID = 1L;

    private String roomId, roomNumber, roomType;
    private int capacity;
    private double pricePerNight;
    private String status;

    public Room(String roomId, String roomNumber, String roomType,
                int capacity, double pricePerNight, String status) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.status = status;
    }

    public String getRoomId() { return roomId; }
    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public int getCapacity() { return capacity; }
    public double getPricePerNight() { return pricePerNight; }
    public String getStatus() { return status; }

    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public void setStatus(String status) { this.status = status; }
}

class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

    private String reservationId, guestId, roomId;
    private LocalDate checkInDate, checkOutDate;
    private int numberOfGuests;
    private String status;

    public Reservation(String reservationId, String guestId, String roomId,
                       LocalDate checkInDate, LocalDate checkOutDate,
                       int numberOfGuests, String status) {
        this.reservationId = reservationId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfGuests = numberOfGuests;
        this.status = status;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestId() { return guestId; }
    public String getRoomId() { return roomId; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public int getNumberOfGuests() { return numberOfGuests; }
    public String getStatus() { return status; }

    public void setGuestId(String guestId) { this.guestId = guestId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }
    public void setStatus(String status) { this.status = status; }
}

class Payment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String paymentId;
    private String reservationId;
    private LocalDate paymentDate;
    private double amount;
    private String paymentMethod;

    public Payment(String paymentId, String reservationId,
                   LocalDate paymentDate, double amount,
                   String paymentMethod) {
        this.paymentId = paymentId;
        this.reservationId = reservationId;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentId() { return paymentId; }
    public String getReservationId() { return reservationId; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);

    private static final String DATA_DIRECTORY = "data";
    private static final String GUEST_FILE = DATA_DIRECTORY + "/guests.dat";
    private static final String ROOM_FILE = DATA_DIRECTORY + "/rooms.dat";
    private static final String RESERVATION_FILE = DATA_DIRECTORY + "/reservations.dat";
    private static final String PAYMENT_FILE = DATA_DIRECTORY + "/payments.dat";

    private static ArrayList<Guest> guests = new ArrayList<>();
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Reservation> reservations = new ArrayList<>();
    private static ArrayList<Payment> payments = new ArrayList<>();

    private static int nextGuestNumber = 1001;
    private static int nextRoomNumber = 1001;
    private static int nextReservationNumber = 1001;
    private static int nextPaymentNumber = 1001;

    public static void main(String[] args) {
        createDataDirectory();

        loadGuests();
        loadRooms();
        loadReservations();
        loadPayments();

        updateNextGuestNumber();
        updateNextRoomNumber();
        updateNextReservationNumber();
        updateNextPaymentNumber();

        System.out.println("======================================");
        System.out.println(" HOTEL RESERVATION MANAGEMENT SYSTEM");
        System.out.println("======================================");

        mainMenu();
    }

    private static void createDataDirectory() {
        File directory = new File(DATA_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    // ==================== MAIN MENU ====================

    private static void mainMenu() {
        int choice;

        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Guest Management");
            System.out.println("2. Room Management");
            System.out.println("3. Reservation Management");
            System.out.println("4. Payment Management");
            System.out.println("5. Reports");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: guestMenu(); break;
                case 2: roomMenu(); break;
                case 3: reservationMenu(); break;
                case 4: paymentMenu(); break;
                case 5:
                    System.out.println("Reports will be implemented in a future commit.");
                    break;
                case 6:
                    System.out.println("Thank you for using the Hotel Reservation Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    // ==================== GUEST MANAGEMENT ====================

    private static void guestMenu() {
        int choice;

        do {
            System.out.println("\n========== GUEST MANAGEMENT ==========");
            System.out.println("1. Register Guest");
            System.out.println("2. View All Guests");
            System.out.println("3. Search Guest");
            System.out.println("4. Update Guest");
            System.out.println("5. Delete Guest");
            System.out.println("6. Return to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: registerGuest(); break;
                case 2: viewAllGuests(); break;
                case 3: searchGuest(); break;
                case 4: updateGuest(); break;
                case 5: deleteGuest(); break;
                case 6: break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    private static void registerGuest() {
        System.out.println("\n========== REGISTER GUEST ==========");

        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter identification number: ");
        String identification = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()
                || identification.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        for (Guest guest : guests) {
            if (guest.getIdentificationNumber().equalsIgnoreCase(identification)) {
                System.out.println("A guest with that identification number already exists.");
                return;
            }
        }

        String guestId = "G" + nextGuestNumber++;
        guests.add(new Guest(guestId, name, phone, email, identification));
        saveGuests();

        System.out.println("Guest registered successfully.");
        System.out.println("Guest ID: " + guestId);
    }

    private static void viewAllGuests() {
        System.out.println("\n========== ALL GUESTS ==========");

        if (guests.isEmpty()) {
            System.out.println("No guest records found.");
            return;
        }

        for (Guest guest : guests) {
            displayGuest(guest);
        }
    }

    private static void searchGuest() {
        System.out.println("\n========== SEARCH GUEST ==========");
        System.out.print("Enter Guest ID: ");
        String id = scanner.nextLine().trim();

        Guest guest = findGuestById(id);

        if (guest == null) {
            System.out.println("Guest not found.");
        } else {
            displayGuest(guest);
        }
    }

    private static void updateGuest() {
        System.out.println("\n========== UPDATE GUEST ==========");
        System.out.print("Enter Guest ID: ");
        String id = scanner.nextLine().trim();

        Guest guest = findGuestById(id);

        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        displayGuest(guest);

        System.out.print("Enter new full name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter new phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter new identification number: ");
        String identification = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()
                || identification.isEmpty()) {
            System.out.println("All fields are required. Guest was not updated.");
            return;
        }

        for (Guest existing : guests) {
            if (!existing.getGuestId().equals(guest.getGuestId())
                    && existing.getIdentificationNumber().equalsIgnoreCase(identification)) {
                System.out.println("Another guest already uses that identification number.");
                return;
            }
        }

        guest.setFullName(name);
        guest.setPhoneNumber(phone);
        guest.setEmail(email);
        guest.setIdentificationNumber(identification);
        saveGuests();

        System.out.println("Guest updated successfully.");
    }

    private static void deleteGuest() {
        System.out.println("\n========== DELETE GUEST ==========");
        System.out.print("Enter Guest ID: ");
        String id = scanner.nextLine().trim();

        Guest guest = findGuestById(id);

        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        for (Reservation reservation : reservations) {
            if (reservation.getGuestId().equalsIgnoreCase(id)
                    && !reservation.getStatus().equalsIgnoreCase("Cancelled")) {
                System.out.println("Cannot delete guest. The guest has an active reservation.");
                return;
            }
        }

        displayGuest(guest);

        System.out.print("Are you sure you want to delete this guest? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            guests.remove(guest);
            saveGuests();
            System.out.println("Guest deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static Guest findGuestById(String id) {
        for (Guest guest : guests) {
            if (guest.getGuestId().equalsIgnoreCase(id)) {
                return guest;
            }
        }
        return null;
    }

    private static void displayGuest(Guest guest) {
        System.out.println("--------------------------------------");
        System.out.println("Guest ID: " + guest.getGuestId());
        System.out.println("Full Name: " + guest.getFullName());
        System.out.println("Phone Number: " + guest.getPhoneNumber());
        System.out.println("Email: " + guest.getEmail());
        System.out.println("Identification Number: " + guest.getIdentificationNumber());
        System.out.println("--------------------------------------");
    }

    // ==================== ROOM MANAGEMENT ====================

    private static void roomMenu() {
        int choice;

        do {
            System.out.println("\n========== ROOM MANAGEMENT ==========");
            System.out.println("1. Register Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Search Room");
            System.out.println("4. Update Room");
            System.out.println("5. Delete Room");
            System.out.println("6. Return to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: registerRoom(); break;
                case 2: viewAllRooms(); break;
                case 3: searchRoom(); break;
                case 4: updateRoom(); break;
                case 5: deleteRoom(); break;
                case 6: break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    private static void registerRoom() {
        System.out.println("\n========== REGISTER ROOM ==========");

        System.out.print("Enter room number: ");
        String roomNumber = scanner.nextLine().trim();

        if (roomNumber.isEmpty()) {
            System.out.println("Room number is required.");
            return;
        }

        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                System.out.println("That room number already exists.");
                return;
            }
        }

        System.out.print("Enter room type (Single/Double/Suite): ");
        String roomType = scanner.nextLine().trim();

        System.out.print("Enter room capacity: ");
        int capacity = readInt();

        System.out.print("Enter price per night (KSh): ");
        double price = readDouble();

        if (roomType.isEmpty() || capacity <= 0 || !Double.isFinite(price) || price <= 0) {
            System.out.println("Invalid room details.");
            return;
        }

        String roomId = "R" + nextRoomNumber++;
        rooms.add(new Room(roomId, roomNumber, roomType, capacity,
                price, "Available"));
        saveRooms();

        System.out.println("Room registered successfully.");
        System.out.println("Room ID: " + roomId);
    }

    private static void viewAllRooms() {
        System.out.println("\n========== ALL ROOMS ==========");

        if (rooms.isEmpty()) {
            System.out.println("No room records found.");
            return;
        }

        for (Room room : rooms) {
            displayRoom(room);
        }
    }

    private static void searchRoom() {
        System.out.println("\n========== SEARCH ROOM ==========");
        System.out.print("Enter Room ID: ");
        String id = scanner.nextLine().trim();

        Room room = findRoomById(id);

        if (room == null) {
            System.out.println("Room not found.");
        } else {
            displayRoom(room);
        }
    }

    private static void updateRoom() {
        System.out.println("\n========== UPDATE ROOM ==========");
        System.out.print("Enter Room ID: ");
        String id = scanner.nextLine().trim();

        Room room = findRoomById(id);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        displayRoom(room);

        System.out.print("Enter new room number: ");
        String roomNumber = scanner.nextLine().trim();

        System.out.print("Enter new room type: ");
        String roomType = scanner.nextLine().trim();

        System.out.print("Enter new capacity: ");
        int capacity = readInt();

        System.out.print("Enter new price per night (KSh): ");
        double price = readDouble();

        System.out.print("Enter new status (Available/Occupied/Maintenance): ");
        String status = scanner.nextLine().trim();

        if (roomNumber.isEmpty() || roomType.isEmpty() || capacity <= 0
                || !Double.isFinite(price) || price <= 0 || status.isEmpty()) {
            System.out.println("Invalid details. Room was not updated.");
            return;
        }

        for (Room existing : rooms) {
            if (!existing.getRoomId().equals(room.getRoomId())
                    && existing.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                System.out.println("Another room already uses that room number.");
                return;
            }
        }

        room.setRoomNumber(roomNumber);
        room.setRoomType(roomType);
        room.setCapacity(capacity);
        room.setPricePerNight(price);
        room.setStatus(status);
        saveRooms();

        System.out.println("Room updated successfully.");
    }

    private static void deleteRoom() {
        System.out.println("\n========== DELETE ROOM ==========");
        System.out.print("Enter Room ID: ");
        String id = scanner.nextLine().trim();

        Room room = findRoomById(id);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        for (Reservation reservation : reservations) {
            if (reservation.getRoomId().equalsIgnoreCase(id)
                    && !reservation.getStatus().equalsIgnoreCase("Cancelled")) {
                System.out.println("Cannot delete room. The room has an active reservation.");
                return;
            }
        }

        displayRoom(room);

        System.out.print("Are you sure you want to delete this room? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            rooms.remove(room);
            saveRooms();
            System.out.println("Room deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static Room findRoomById(String id) {
        for (Room room : rooms) {
            if (room.getRoomId().equalsIgnoreCase(id)) {
                return room;
            }
        }
        return null;
    }

    private static void displayRoom(Room room) {
        System.out.println("--------------------------------------");
        System.out.println("Room ID: " + room.getRoomId());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Capacity: " + room.getCapacity());
        System.out.println("Price Per Night: KSh " + room.getPricePerNight());
        System.out.println("Status: " + room.getStatus());
        System.out.println("--------------------------------------");
    }

    // ==================== RESERVATION MANAGEMENT ====================

    private static void reservationMenu() {
        int choice;

        do {
            System.out.println("\n========== RESERVATION MANAGEMENT ==========");
            System.out.println("1. Register Reservation");
            System.out.println("2. View All Reservations");
            System.out.println("3. Search Reservation");
            System.out.println("4. Update Reservation");
            System.out.println("5. Delete Reservation");
            System.out.println("6. Cancel Reservation");
            System.out.println("7. View Reservation History");
            System.out.println("8. Filter and Sort Reservations");
            System.out.println("9. Return to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: registerReservation(); break;
                case 2: viewAllReservations(); break;
                case 3: searchReservation(); break;
                case 4: updateReservation(); break;
                case 5: deleteReservation(); break;
                case 6: cancelReservation(); break;
                case 7: viewReservationHistory(); break;
                case 8: reservationFilterSortMenu(); break;
                case 9: break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 9);
    }

    private static void registerReservation() {
        System.out.println("\n========== REGISTER RESERVATION ==========");

        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine().trim();

        if (findGuestById(guestId) == null) {
            System.out.println("Guest not found. Register the guest first.");
            return;
        }

        System.out.print("Enter Room ID: ");
        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("Room is not available for reservation.");
            return;
        }

        System.out.print("Enter check-in date (YYYY-MM-DD): ");
        LocalDate checkIn = readDate();

        if (checkIn == null || checkIn.isBefore(LocalDate.now())) {
            System.out.println("Invalid check-in date.");
            return;
        }

        System.out.print("Enter check-out date (YYYY-MM-DD): ");
        LocalDate checkOut = readDate();

        if (checkOut == null || !checkOut.isAfter(checkIn)) {
            System.out.println("Check-out date must be after check-in date.");
            return;
        }

        System.out.print("Enter number of guests: ");
        int numberOfGuests = readInt();

        if (numberOfGuests <= 0 || numberOfGuests > room.getCapacity()) {
            System.out.println("Number of guests exceeds room capacity or is invalid.");
            return;
        }

        if (!isRoomAvailable(roomId, checkIn, checkOut)) {
            System.out.println("Room is already reserved for the selected dates.");
            return;
        }

        String reservationId = "RES" + nextReservationNumber++;

        reservations.add(new Reservation(
                reservationId, guestId, roomId, checkIn, checkOut,
                numberOfGuests, "Confirmed"
        ));

        saveReservations();

        System.out.println("Reservation registered successfully.");
        System.out.println("Reservation ID: " + reservationId);
    }

    private static void viewAllReservations() {
        System.out.println("\n========== ALL RESERVATIONS ==========");

        if (reservations.isEmpty()) {
            System.out.println("No reservation records found.");
            return;
        }

        for (Reservation reservation : reservations) {
            displayReservation(reservation);
        }
    }

    private static void searchReservation() {
        System.out.println("\n========== SEARCH RESERVATION ==========");
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();

        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
        } else {
            displayReservation(reservation);
        }
    }

    private static void updateReservation() {
        System.out.println("\n========== UPDATE RESERVATION ==========");
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();

        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        displayReservation(reservation);

        if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Cancelled reservations cannot be updated.");
            return;
        }

        if (hasPaymentsForReservation(id)) {
            System.out.println("This reservation has payment records and cannot be updated.");
            return;
        }

        System.out.print("Enter new Guest ID: ");
        String guestId = scanner.nextLine().trim();

        if (findGuestById(guestId) == null) {
            System.out.println("Guest not found. Reservation was not updated.");
            return;
        }

        System.out.print("Enter new Room ID: ");
        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null || !room.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("Room not found or is not available.");
            return;
        }

        System.out.print("Enter new check-in date (YYYY-MM-DD): ");
        LocalDate checkIn = readDate();

        if (checkIn == null || checkIn.isBefore(LocalDate.now())) {
            System.out.println("Invalid check-in date.");
            return;
        }

        System.out.print("Enter new check-out date (YYYY-MM-DD): ");
        LocalDate checkOut = readDate();

        if (checkOut == null || !checkOut.isAfter(checkIn)) {
            System.out.println("Invalid check-out date.");
            return;
        }

        System.out.print("Enter new number of guests: ");
        int numberOfGuests = readInt();

        if (numberOfGuests <= 0 || numberOfGuests > room.getCapacity()) {
            System.out.println("Invalid number of guests.");
            return;
        }

        if (!isRoomAvailableForUpdate(roomId, checkIn, checkOut, reservation)) {
            System.out.println("Room is already reserved for the selected dates.");
            return;
        }

        reservation.setGuestId(guestId);
        reservation.setRoomId(roomId);
        reservation.setCheckInDate(checkIn);
        reservation.setCheckOutDate(checkOut);
        reservation.setNumberOfGuests(numberOfGuests);

        saveReservations();
        System.out.println("Reservation updated successfully.");
    }

    private static void deleteReservation() {
        System.out.println("\n========== DELETE RESERVATION ==========");
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();

        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (hasPaymentsForReservation(id)) {
            System.out.println("Cannot delete this reservation because it has payment records.");
            return;
        }

        displayReservation(reservation);

        System.out.print("Are you sure you want to permanently delete this reservation? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            reservations.remove(reservation);
            saveReservations();
            System.out.println("Reservation deleted successfully.");
        } else {
            System.out.println("Reservation deletion cancelled.");
        }
    }

    private static void cancelReservation() {
        System.out.println("\n========== CANCEL RESERVATION ==========");
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();

        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        displayReservation(reservation);

        if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("This reservation has already been cancelled.");
            return;
        }

        if (hasPaymentsForReservation(id)) {
            System.out.println("This reservation has payment records.");
            System.out.println("Resolve the recorded payments before cancelling it.");
            return;
        }

        System.out.print("Are you sure you want to cancel this reservation? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            reservation.setStatus("Cancelled");
            saveReservations();
            System.out.println("Reservation cancelled successfully.");
        } else {
            System.out.println("Reservation cancellation aborted.");
        }
    }

    private static void viewReservationHistory() {
        System.out.println("\n========== RESERVATION HISTORY ==========");

        if (reservations.isEmpty()) {
            System.out.println("No reservation history found.");
            return;
        }

        int confirmedCount = 0;
        int cancelledCount = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Confirmed")) {
                confirmedCount++;
            } else if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
                cancelledCount++;
            }
        }

        System.out.println("Total Reservation Records: " + reservations.size());
        System.out.println("Confirmed Reservations: " + confirmedCount);
        System.out.println("Cancelled Reservations: " + cancelledCount);

        for (Reservation reservation : reservations) {
            displayReservation(reservation);
        }

        System.out.println("History is displayed in read-only mode.");
    }

    // ==================== RESERVATION FILTERING AND SORTING ====================

    private static void reservationFilterSortMenu() {
        int choice;

        do {
            System.out.println("\n========== RESERVATION FILTERING AND SORTING ==========");
            System.out.println("1. Filter by Status");
            System.out.println("2. Filter by Guest ID");
            System.out.println("3. Filter by Room ID");
            System.out.println("4. Sort by Check-in Date (Earliest First)");
            System.out.println("5. Sort by Check-in Date (Latest First)");
            System.out.println("6. View All Reservations");
            System.out.println("7. Return to Reservation Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: filterReservationsByStatus(); break;
                case 2: filterReservationsByGuest(); break;
                case 3: filterReservationsByRoom(); break;
                case 4: sortReservationsByCheckIn(true); break;
                case 5: sortReservationsByCheckIn(false); break;
                case 6: viewAllReservations(); break;
                case 7: break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 7);
    }

    private static void filterReservationsByStatus() {
        System.out.println("\n========== FILTER BY STATUS ==========");
        System.out.println("1. Confirmed");
        System.out.println("2. Cancelled");
        System.out.print("Select status: ");

        int choice = readInt();
        String status;

        if (choice == 1) {
            status = "Confirmed";
        } else if (choice == 2) {
            status = "Cancelled";
        } else {
            System.out.println("Invalid status selection.");
            return;
        }

        ArrayList<Reservation> results = new ArrayList<>();

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase(status)) {
                results.add(reservation);
            }
        }

        displayFilteredReservations(results, "Status: " + status);
    }

    private static void filterReservationsByGuest() {
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine().trim();

        ArrayList<Reservation> results = new ArrayList<>();

        for (Reservation reservation : reservations) {
            if (reservation.getGuestId().equalsIgnoreCase(guestId)) {
                results.add(reservation);
            }
        }

        displayFilteredReservations(results, "Guest ID: " + guestId);
    }

    private static void filterReservationsByRoom() {
        System.out.print("Enter Room ID: ");
        String roomId = scanner.nextLine().trim();

        ArrayList<Reservation> results = new ArrayList<>();

        for (Reservation reservation : reservations) {
            if (reservation.getRoomId().equalsIgnoreCase(roomId)) {
                results.add(reservation);
            }
        }

        displayFilteredReservations(results, "Room ID: " + roomId);
    }

    private static void sortReservationsByCheckIn(boolean ascending) {
        if (reservations.isEmpty()) {
            System.out.println("No reservation records found.");
            return;
        }

        ArrayList<Reservation> sortedReservations = new ArrayList<>(reservations);

        Comparator<Reservation> comparator =
                Comparator.comparing(Reservation::getCheckInDate);

        if (!ascending) {
            comparator = comparator.reversed();
        }

        sortedReservations.sort(comparator);

        String order = ascending ? "Earliest First" : "Latest First";
        displayFilteredReservations(sortedReservations, "Check-in Date: " + order);
    }

    private static void displayFilteredReservations(
            ArrayList<Reservation> results, String description) {

        System.out.println("\n========== RESERVATION RESULTS ==========");
        System.out.println("Filter: " + description);
        System.out.println("Matching Records: " + results.size());

        if (results.isEmpty()) {
            System.out.println("No matching reservations found.");
            return;
        }

        for (Reservation reservation : results) {
            displayReservation(reservation);
        }
    }

    // ==================== PAYMENT MANAGEMENT ====================

    private static void paymentMenu() {
        int choice;

        do {
            System.out.println("\n========== PAYMENT MANAGEMENT ==========");
            System.out.println("1. Register Payment");
            System.out.println("2. View All Payments");
            System.out.println("3. Search Payment by Payment ID");
            System.out.println("4. Search Payments by Reservation ID");
            System.out.println("5. View Reservation Payment Status");
            System.out.println("6. Update Payment");
            System.out.println("7. Delete Payment");
            System.out.println("8. View Reservation Payment History");
            System.out.println("9. Filter Payments by Method");
            System.out.println("10. Sort Payments by Date");
            System.out.println("11. View Revenue and Outstanding Balances");
            System.out.println("12. Return to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: registerPayment(); break;
                case 2: viewAllPayments(); break;
                case 3: searchPaymentById(); break;
                case 4: searchPaymentsByReservation(); break;
                case 5: viewReservationPaymentStatus(); break;
                case 6: updatePayment(); break;
                case 7: deletePayment(); break;
                case 8: viewReservationPaymentHistory(); break;
                case 9: filterPaymentsByMethod(); break;
                case 10: sortPaymentsByDate(); break;
                case 11: viewRevenueAndOutstandingBalances(); break;
                case 12: break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 12);
    }

    private static void registerPayment() {
        System.out.println("\n========== REGISTER PAYMENT ==========");

        System.out.print("Enter Reservation ID: ");
        String reservationId = scanner.nextLine().trim();

        Reservation reservation = findReservationById(reservationId);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Payments cannot be registered for cancelled reservations.");
            return;
        }

        Room room = findRoomById(reservation.getRoomId());

        if (room == null) {
            System.out.println("The room linked to this reservation could not be found.");
            return;
        }

        double totalCost = calculateReservationCost(reservation);
        double amountPaid = getTotalPaid(reservationId);
        double balance = totalCost - amountPaid;

        System.out.println("\n========== RESERVATION PAYMENT SUMMARY ==========");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Price Per Night: KSh " + room.getPricePerNight());
        System.out.println("Number of Nights: " +
                ChronoUnit.DAYS.between(reservation.getCheckInDate(), reservation.getCheckOutDate()));
        System.out.printf("Total Reservation Cost: KSh %.2f%n", totalCost);
        System.out.printf("Amount Already Paid: KSh %.2f%n", amountPaid);
        System.out.printf("Outstanding Balance: KSh %.2f%n", balance);

        if (balance <= 0.001) {
            System.out.println("This reservation has already been fully paid.");
            return;
        }

        System.out.print("\nEnter payment amount (KSh): ");
        double amount = readDouble();

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Payment amount must be greater than zero.");
            return;
        }

        if (amount > balance + 0.001) {
            System.out.printf("Payment exceeds the outstanding balance of KSh %.2f%n", balance);
            return;
        }

        String method = selectPaymentMethod();

        if (method == null) {
            System.out.println("Invalid payment method. Payment was not recorded.");
            return;
        }

        String paymentId = "PAY" + nextPaymentNumber++;

        payments.add(new Payment(
                paymentId, reservationId, LocalDate.now(), amount, method));

        savePayments();

        System.out.println("Payment recorded successfully.");
        System.out.println("Payment ID: " + paymentId);
        displayReservationPaymentStatus(reservation);
    }

    private static String selectPaymentMethod() {
        System.out.println("\nSelect payment method:");
        System.out.println("1. Cash");
        System.out.println("2. M-Pesa");
        System.out.println("3. Bank Transfer");
        System.out.println("4. Card");
        System.out.print("Enter choice: ");

        int choice = readInt();

        switch (choice) {
            case 1: return "Cash";
            case 2: return "M-Pesa";
            case 3: return "Bank Transfer";
            case 4: return "Card";
            default: return null;
        }
    }

    private static void viewAllPayments() {
        System.out.println("\n========== ALL PAYMENT RECORDS ==========");

        if (payments.isEmpty()) {
            System.out.println("No payment records found.");
            return;
        }

        for (Payment payment : payments) {
            displayPayment(payment);
        }

        System.out.println("Total Payment Records: " + payments.size());
    }

    private static void searchPaymentById() {
        System.out.println("\n========== SEARCH PAYMENT ==========");
        System.out.print("Enter Payment ID: ");
        String id = scanner.nextLine().trim();

        Payment payment = findPaymentById(id);

        if (payment == null) {
            System.out.println("Payment not found.");
        } else {
            displayPayment(payment);
        }
    }

    private static void searchPaymentsByReservation() {
        System.out.println("\n========== SEARCH PAYMENTS BY RESERVATION ==========");
        System.out.print("Enter Reservation ID: ");
        String reservationId = scanner.nextLine().trim();

        ArrayList<Payment> results = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getReservationId().equalsIgnoreCase(reservationId)) {
                results.add(payment);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No payment records found for that reservation.");
            return;
        }

        for (Payment payment : results) {
            displayPayment(payment);
        }

        System.out.printf("Total Paid: KSh %.2f%n", getTotalPaid(reservationId));
    }

    private static void viewReservationPaymentStatus() {
        System.out.println("\n========== RESERVATION PAYMENT STATUS ==========");
        System.out.print("Enter Reservation ID: ");
        String reservationId = scanner.nextLine().trim();

        Reservation reservation = findReservationById(reservationId);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        displayReservationPaymentStatus(reservation);
    }

    private static void updatePayment() {
        System.out.println("\n========== UPDATE PAYMENT ==========");
        System.out.print("Enter Payment ID: ");
        String id = scanner.nextLine().trim();

        Payment payment = findPaymentById(id);

        if (payment == null) {
            System.out.println("Payment not found.");
            return;
        }

        displayPayment(payment);

        Reservation reservation = findReservationById(payment.getReservationId());

        if (reservation == null) {
            System.out.println("The linked reservation could not be found.");
            return;
        }

        if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Payments linked to cancelled reservations cannot be updated.");
            return;
        }

        System.out.println("\nEnter the new payment details.");

        System.out.print("Enter new payment date (YYYY-MM-DD): ");
        LocalDate newDate = readDate();

        if (newDate == null || newDate.isAfter(LocalDate.now())) {
            System.out.println("Invalid payment date. It cannot be in the future.");
            return;
        }

        System.out.print("Enter new payment amount (KSh): ");
        double newAmount = readDouble();

        if (!Double.isFinite(newAmount) || newAmount <= 0) {
            System.out.println("Payment amount must be greater than zero.");
            return;
        }

        double totalCost = calculateReservationCost(reservation);
        double otherPayments = getTotalPaid(reservation.getReservationId())
                - payment.getAmount();

        double remainingAllowed = totalCost - otherPayments;

        if (newAmount > remainingAllowed + 0.001) {
            System.out.printf("Amount exceeds the allowed balance of KSh %.2f%n",
                    remainingAllowed);
            return;
        }

        System.out.println("\nSelect the new payment method:");
        String newMethod = selectPaymentMethod();

        if (newMethod == null) {
            System.out.println("Invalid payment method. Payment was not updated.");
            return;
        }

        payment.setPaymentDate(newDate);
        payment.setAmount(newAmount);
        payment.setPaymentMethod(newMethod);

        savePayments();

        System.out.println("Payment updated successfully.");
        displayPayment(payment);
        displayReservationPaymentStatus(reservation);
    }

    private static void deletePayment() {
        System.out.println("\n========== DELETE PAYMENT ==========");
        System.out.print("Enter Payment ID: ");
        String id = scanner.nextLine().trim();

        Payment payment = findPaymentById(id);

        if (payment == null) {
            System.out.println("Payment not found.");
            return;
        }

        displayPayment(payment);

        System.out.print("Are you sure you want to delete this payment? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            payments.remove(payment);
            savePayments();

            System.out.println("Payment deleted successfully.");

            Reservation reservation = findReservationById(payment.getReservationId());

            if (reservation != null) {
                displayReservationPaymentStatus(reservation);
            }
        } else {
            System.out.println("Payment deletion cancelled.");
        }
    }

    private static void viewReservationPaymentHistory() {
        System.out.println("\n========== RESERVATION PAYMENT HISTORY ==========");
        System.out.print("Enter Reservation ID: ");
        String reservationId = scanner.nextLine().trim();

        Reservation reservation = findReservationById(reservationId);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        ArrayList<Payment> history = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getReservationId().equalsIgnoreCase(reservationId)) {
                history.add(payment);
            }
        }

        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Payment Records: " + history.size());

        if (history.isEmpty()) {
            System.out.println("No payment history found for this reservation.");
        } else {
            history.sort(Comparator.comparing(Payment::getPaymentDate));

            for (Payment payment : history) {
                displayPayment(payment);
            }
        }

        displayReservationPaymentStatus(reservation);
    }

    private static void filterPaymentsByMethod() {
        System.out.println("\n========== FILTER PAYMENTS BY METHOD ==========");
        System.out.println("1. Cash");
        System.out.println("2. M-Pesa");
        System.out.println("3. Bank Transfer");
        System.out.println("4. Card");
        System.out.print("Select payment method: ");

        int choice = readInt();
        String method;

        switch (choice) {
            case 1: method = "Cash"; break;
            case 2: method = "M-Pesa"; break;
            case 3: method = "Bank Transfer"; break;
            case 4: method = "Card"; break;
            default:
                System.out.println("Invalid payment method.");
                return;
        }

        ArrayList<Payment> results = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getPaymentMethod().equalsIgnoreCase(method)) {
                results.add(payment);
            }
        }

        System.out.println("\nPayment Method: " + method);
        System.out.println("Matching Records: " + results.size());

        if (results.isEmpty()) {
            System.out.println("No payments found for this method.");
            return;
        }

        for (Payment payment : results) {
            displayPayment(payment);
        }
    }

    private static void sortPaymentsByDate() {
        System.out.println("\n========== SORT PAYMENTS BY DATE ==========");

        if (payments.isEmpty()) {
            System.out.println("No payment records found.");
            return;
        }

        System.out.println("1. Oldest First");
        System.out.println("2. Newest First");
        System.out.print("Select sorting order: ");

        int choice = readInt();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid sorting choice.");
            return;
        }

        ArrayList<Payment> sortedPayments = new ArrayList<>(payments);

        Comparator<Payment> comparator =
                Comparator.comparing(Payment::getPaymentDate);

        if (choice == 2) {
            comparator = comparator.reversed();
        }

        sortedPayments.sort(comparator);

        System.out.println("\n========== SORTED PAYMENT RECORDS ==========");

        for (Payment payment : sortedPayments) {
            displayPayment(payment);
        }
    }

    private static void viewRevenueAndOutstandingBalances() {
        System.out.println("\n========== REVENUE AND OUTSTANDING BALANCES ==========");

        double revenue = 0;

        for (Payment payment : payments) {
            revenue += payment.getAmount();
        }

        double outstanding = 0;
        int activeReservations = 0;
        int fullyPaidReservations = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
                continue;
            }

            double totalCost = calculateReservationCost(reservation);
            double amountPaid = getTotalPaid(reservation.getReservationId());
            double balance = Math.max(0, totalCost - amountPaid);

            outstanding += balance;
            activeReservations++;

            if (balance <= 0.001) {
                fullyPaidReservations++;
            }
        }

        System.out.printf("Total Revenue Collected: KSh %.2f%n", revenue);
        System.out.printf("Total Outstanding Balance: KSh %.2f%n", outstanding);
        System.out.println("Active Reservations: " + activeReservations);
        System.out.println("Fully Paid Reservations: " + fullyPaidReservations);
        System.out.println("Unpaid or Partially Paid Reservations: "
                + (activeReservations - fullyPaidReservations));
        System.out.println("--------------------------------------");
    }

    private static double calculateReservationCost(Reservation reservation) {
        Room room = findRoomById(reservation.getRoomId());

        if (room == null) {
            return 0;
        }

        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(), reservation.getCheckOutDate());

        return room.getPricePerNight() * nights;
    }

    private static void displayReservationPaymentStatus(Reservation reservation) {
        double totalCost = calculateReservationCost(reservation);
        double amountPaid = getTotalPaid(reservation.getReservationId());
        double balance = Math.max(0, totalCost - amountPaid);

        String status;

        if (amountPaid <= 0.001) {
            status = "Unpaid";
        } else if (amountPaid + 0.001 >= totalCost) {
            status = "Paid";
        } else {
            status = "Partially Paid";
        }

        System.out.println("\n========== PAYMENT STATUS ==========");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.printf("Total Cost: KSh %.2f%n", totalCost);
        System.out.printf("Amount Paid: KSh %.2f%n", amountPaid);
        System.out.printf("Outstanding Balance: KSh %.2f%n", balance);
        System.out.println("Payment Status: " + status);
        System.out.println("--------------------------------------");
    }

    private static void displayPayment(Payment payment) {
        Reservation reservation = findReservationById(payment.getReservationId());

        System.out.println("--------------------------------------");
        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Reservation ID: " + payment.getReservationId());

        if (reservation != null) {
            Guest guest = findGuestById(reservation.getGuestId());
            System.out.println("Guest Name: "
                    + (guest == null ? "Unknown" : guest.getFullName()));
        }

        System.out.println("Payment Date: " + payment.getPaymentDate());
        System.out.printf("Amount: KSh %.2f%n", payment.getAmount());
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("--------------------------------------");
    }

    private static Payment findPaymentById(String id) {
        for (Payment payment : payments) {
            if (payment.getPaymentId().equalsIgnoreCase(id)) {
                return payment;
            }
        }
        return null;
    }

    private static double getTotalPaid(String reservationId) {
        double total = 0;

        for (Payment payment : payments) {
            if (payment.getReservationId().equalsIgnoreCase(reservationId)) {
                total += payment.getAmount();
            }
        }

        return total;
    }

    private static boolean hasPaymentsForReservation(String reservationId) {
        for (Payment payment : payments) {
            if (payment.getReservationId().equalsIgnoreCase(reservationId)) {
                return true;
            }
        }
        return false;
    }

    // ==================== RESERVATION HELPERS ====================

    private static Reservation findReservationById(String id) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equalsIgnoreCase(id)) {
                return reservation;
            }
        }
        return null;
    }

    private static void displayReservation(Reservation reservation) {
        Guest guest = findGuestById(reservation.getGuestId());
        Room room = findRoomById(reservation.getRoomId());

        System.out.println("--------------------------------------");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.println("Guest ID: " + reservation.getGuestId());
        System.out.println("Guest Name: " + (guest == null ? "Unknown" : guest.getFullName()));
        System.out.println("Room ID: " + reservation.getRoomId());
        System.out.println("Room Number: " + (room == null ? "Unknown" : room.getRoomNumber()));
        System.out.println("Check-in Date: " + reservation.getCheckInDate());
        System.out.println("Check-out Date: " + reservation.getCheckOutDate());
        System.out.println("Number of Guests: " + reservation.getNumberOfGuests());
        System.out.println("Status: " + reservation.getStatus());
        System.out.println("--------------------------------------");
    }

    private static boolean isRoomAvailable(String roomId,
                                           LocalDate checkIn,
                                           LocalDate checkOut) {
        for (Reservation existing : reservations) {
            if (existing.getRoomId().equalsIgnoreCase(roomId)
                    && !existing.getStatus().equalsIgnoreCase("Cancelled")) {

                boolean overlaps = checkIn.isBefore(existing.getCheckOutDate())
                        && checkOut.isAfter(existing.getCheckInDate());

                if (overlaps) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isRoomAvailableForUpdate(String roomId,
                                                    LocalDate checkIn,
                                                    LocalDate checkOut,
                                                    Reservation currentReservation) {
        for (Reservation existing : reservations) {
            if (existing.getReservationId().equalsIgnoreCase(
                    currentReservation.getReservationId())) {
                continue;
            }

            if (existing.getRoomId().equalsIgnoreCase(roomId)
                    && !existing.getStatus().equalsIgnoreCase("Cancelled")) {

                boolean overlaps = checkIn.isBefore(existing.getCheckOutDate())
                        && checkOut.isAfter(existing.getCheckInDate());

                if (overlaps) {
                    return false;
                }
            }
        }
        return true;
    }

    // ==================== INPUT HELPERS ====================

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }

    private static LocalDate readDate() {
        try {
            return LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // ==================== FILE PERSISTENCE ====================

    private static void saveGuests() {
        saveData(GUEST_FILE, guests);
    }

    private static void saveRooms() {
        saveData(ROOM_FILE, rooms);
    }

    private static void saveReservations() {
        saveData(RESERVATION_FILE, reservations);
    }

    private static void savePayments() {
        saveData(PAYMENT_FILE, payments);
    }

    private static void saveData(String fileName, Object data) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            output.writeObject(data);
        } catch (IOException e) {
            System.out.println("Error saving data to " + fileName + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadGuests() {
        File file = new File(GUEST_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            guests = (ArrayList<Guest>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading guests: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadRooms() {
        File file = new File(ROOM_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            rooms = (ArrayList<Room>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading rooms: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadReservations() {
        File file = new File(RESERVATION_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            reservations = (ArrayList<Reservation>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadPayments() {
        File file = new File(PAYMENT_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            payments = (ArrayList<Payment>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading payments: " + e.getMessage());
        }
    }

    // ==================== ID GENERATION ====================

    private static void updateNextGuestNumber() {
        for (Guest guest : guests) {
            try {
                int number = Integer.parseInt(guest.getGuestId().substring(1));
                nextGuestNumber = Math.max(nextGuestNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {
            }
        }
    }

    private static void updateNextRoomNumber() {
        for (Room room : rooms) {
            try {
                int number = Integer.parseInt(room.getRoomId().substring(1));
                nextRoomNumber = Math.max(nextRoomNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {
            }
        }
    }

    private static void updateNextReservationNumber() {
        for (Reservation reservation : reservations) {
            try {
                String id = reservation.getReservationId();
                int number = Integer.parseInt(id.substring(3));
                nextReservationNumber = Math.max(nextReservationNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {
            }
        }
    }

    private static void updateNextPaymentNumber() {
        for (Payment payment : payments) {
            try {
                int number = Integer.parseInt(payment.getPaymentId().substring(3));
                nextPaymentNumber = Math.max(nextPaymentNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {
            }
        }
    }
}
