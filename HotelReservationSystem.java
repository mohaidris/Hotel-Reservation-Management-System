
import java.io.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.nio.file.*;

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
    public void setFullName(String value) { fullName = value; }
    public void setPhoneNumber(String value) { phoneNumber = value; }
    public void setEmail(String value) { email = value; }
    public void setIdentificationNumber(String value) { identificationNumber = value; }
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
    public void setRoomNumber(String value) { roomNumber = value; }
    public void setRoomType(String value) { roomType = value; }
    public void setCapacity(int value) { capacity = value; }
    public void setPricePerNight(double value) { pricePerNight = value; }
    public void setStatus(String value) { status = value; }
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
    public void setGuestId(String value) { guestId = value; }
    public void setRoomId(String value) { roomId = value; }
    public void setCheckInDate(LocalDate value) { checkInDate = value; }
    public void setCheckOutDate(LocalDate value) { checkOutDate = value; }
    public void setNumberOfGuests(int value) { numberOfGuests = value; }
    public void setStatus(String value) { status = value; }
}

class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    private String paymentId, reservationId;
    private LocalDate paymentDate;
    private double amount;
    private String paymentMethod;

    public Payment(String paymentId, String reservationId,
                   LocalDate paymentDate, double amount, String paymentMethod) {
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
    public void setPaymentDate(LocalDate value) { paymentDate = value; }
    public void setAmount(double value) { amount = value; }
    public void setPaymentMethod(String value) { paymentMethod = value; }
}

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);

    private static final String DATA_DIRECTORY = "data";
    private static final String GUEST_FILE = DATA_DIRECTORY + "/guests.dat";
    private static final String ROOM_FILE = DATA_DIRECTORY + "/rooms.dat";
    private static final String RESERVATION_FILE = DATA_DIRECTORY + "/reservations.dat";
    private static final String PAYMENT_FILE = DATA_DIRECTORY + "/payments.dat";
    private static final String REPORT_DIRECTORY = "reports";
    private static final String REPORT_FILE = REPORT_DIRECTORY + "/financial_report.txt";

    private static ArrayList<Guest> guests = new ArrayList<>();
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Reservation> reservations = new ArrayList<>();
    private static ArrayList<Payment> payments = new ArrayList<>();

    private static int nextGuestNumber = 1001;
    private static int nextRoomNumber = 1001;
    private static int nextReservationNumber = 1001;
    private static int nextPaymentNumber = 1001;

    public static void main(String[] args) {
        createDirectories();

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

    private static void createDirectories() {
        new File(DATA_DIRECTORY).mkdirs();
        new File(REPORT_DIRECTORY).mkdirs();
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
                case 5: reportsMenu(); break;
                case 6: System.out.println("Thank you for using the system."); break;
                default: System.out.println("Invalid choice.");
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
                default: System.out.println("Invalid choice.");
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
                System.out.println("That identification number already exists.");
                return;
            }
        }

        String id = "G" + nextGuestNumber++;
        guests.add(new Guest(id, name, phone, email, identification));
        saveGuests();
        System.out.println("Guest registered successfully. Guest ID: " + id);
    }

    private static void viewAllGuests() {
        System.out.println("\n========== ALL GUESTS ==========");
        if (guests.isEmpty()) {
            System.out.println("No guest records found.");
            return;
        }
        for (Guest guest : guests) displayGuest(guest);
    }

    private static void searchGuest() {
        System.out.print("Enter Guest ID: ");
        Guest guest = findGuestById(scanner.nextLine().trim());
        if (guest == null) System.out.println("Guest not found.");
        else displayGuest(guest);
    }

    private static void updateGuest() {
        System.out.print("Enter Guest ID: ");
        Guest guest = findGuestById(scanner.nextLine().trim());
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
            System.out.println("All fields are required.");
            return;
        }

        for (Guest existing : guests) {
            if (!existing.getGuestId().equals(guest.getGuestId())
                    && existing.getIdentificationNumber().equalsIgnoreCase(identification)) {
                System.out.println("Another guest uses that identification number.");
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
                System.out.println("Cannot delete guest with an active reservation.");
                return;
            }
        }

        displayGuest(guest);
        System.out.print("Confirm deletion (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            guests.remove(guest);
            saveGuests();
            System.out.println("Guest deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static Guest findGuestById(String id) {
        for (Guest guest : guests)
            if (guest.getGuestId().equalsIgnoreCase(id)) return guest;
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
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    private static void registerRoom() {
        System.out.print("Enter room number: ");
        String number = scanner.nextLine().trim();

        if (number.isEmpty()) {
            System.out.println("Room number is required.");
            return;
        }

        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(number)) {
                System.out.println("Room number already exists.");
                return;
            }
        }

        System.out.print("Enter room type: ");
        String type = scanner.nextLine().trim();
        System.out.print("Enter room capacity: ");
        int capacity = readInt();
        System.out.print("Enter price per night (KSh): ");
        double price = readDouble();

        if (type.isEmpty() || capacity <= 0 || !Double.isFinite(price) || price <= 0) {
            System.out.println("Invalid room details.");
            return;
        }

        String id = "R" + nextRoomNumber++;
        rooms.add(new Room(id, number, type, capacity, price, "Available"));
        saveRooms();
        System.out.println("Room registered successfully. Room ID: " + id);
    }

    private static void viewAllRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No room records found.");
            return;
        }
        for (Room room : rooms) displayRoom(room);
    }

    private static void searchRoom() {
        System.out.print("Enter Room ID: ");
        Room room = findRoomById(scanner.nextLine().trim());
        if (room == null) System.out.println("Room not found.");
        else displayRoom(room);
    }

    private static void updateRoom() {
        System.out.print("Enter Room ID: ");
        Room room = findRoomById(scanner.nextLine().trim());
        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        displayRoom(room);
        System.out.print("Enter new room number: ");
        String number = scanner.nextLine().trim();
        System.out.print("Enter new room type: ");
        String type = scanner.nextLine().trim();
        System.out.print("Enter new capacity: ");
        int capacity = readInt();
        System.out.print("Enter new price per night (KSh): ");
        double price = readDouble();
        System.out.print("Enter new status (Available/Occupied/Maintenance): ");
        String status = scanner.nextLine().trim();

        if (number.isEmpty() || type.isEmpty() || capacity <= 0
                || !Double.isFinite(price) || price <= 0 || status.isEmpty()) {
            System.out.println("Invalid room details.");
            return;
        }

        for (Room existing : rooms) {
            if (!existing.getRoomId().equals(room.getRoomId())
                    && existing.getRoomNumber().equalsIgnoreCase(number)) {
                System.out.println("Another room uses that number.");
                return;
            }
        }

        room.setRoomNumber(number);
        room.setRoomType(type);
        room.setCapacity(capacity);
        room.setPricePerNight(price);
        room.setStatus(status);
        saveRooms();
        System.out.println("Room updated successfully.");
    }

    private static void deleteRoom() {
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
                System.out.println("Cannot delete a room with an active reservation.");
                return;
            }
        }

        displayRoom(room);
        System.out.print("Confirm deletion (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            rooms.remove(room);
            saveRooms();
            System.out.println("Room deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static Room findRoomById(String id) {
        for (Room room : rooms)
            if (room.getRoomId().equalsIgnoreCase(id)) return room;
        return null;
    }

    private static void displayRoom(Room room) {
        System.out.println("--------------------------------------");
        System.out.println("Room ID: " + room.getRoomId());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Capacity: " + room.getCapacity());
        System.out.printf("Price Per Night: KSh %.2f%n", room.getPricePerNight());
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
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 9);
    }

    private static void registerReservation() {
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine().trim();

        if (findGuestById(guestId) == null) {
            System.out.println("Guest not found.");
            return;
        }

        System.out.print("Enter Room ID: ");
        String roomId = scanner.nextLine().trim();
        Room room = findRoomById(roomId);

        if (room == null || !room.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("Room not found or unavailable.");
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
            System.out.println("Invalid check-out date.");
            return;
        }

        System.out.print("Enter number of guests: ");
        int numberOfGuests = readInt();

        if (numberOfGuests <= 0 || numberOfGuests > room.getCapacity()) {
            System.out.println("Invalid number of guests.");
            return;
        }

        if (!isRoomAvailable(roomId, checkIn, checkOut)) {
            System.out.println("Room is already reserved for those dates.");
            return;
        }

        String id = "RES" + nextReservationNumber++;
        reservations.add(new Reservation(id, guestId, roomId, checkIn,
                checkOut, numberOfGuests, "Confirmed"));
        saveReservations();
        System.out.println("Reservation registered. Reservation ID: " + id);
    }

    private static void viewAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservation records found.");
            return;
        }
        for (Reservation reservation : reservations) displayReservation(reservation);
    }

    private static void searchReservation() {
        System.out.print("Enter Reservation ID: ");
        Reservation reservation = findReservationById(scanner.nextLine().trim());
        if (reservation == null) System.out.println("Reservation not found.");
        else displayReservation(reservation);
    }

    private static void updateReservation() {
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();
        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (reservation.getStatus().equalsIgnoreCase("Cancelled")
                || hasPaymentsForReservation(id)) {
            System.out.println("This reservation cannot be updated.");
            return;
        }

        System.out.print("Enter new Guest ID: ");
        String guestId = scanner.nextLine().trim();
        if (findGuestById(guestId) == null) {
            System.out.println("Guest not found.");
            return;
        }

        System.out.print("Enter new Room ID: ");
        String roomId = scanner.nextLine().trim();
        Room room = findRoomById(roomId);

        if (room == null || !room.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("Room not found or unavailable.");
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
        int count = readInt();
        if (count <= 0 || count > room.getCapacity()) {
            System.out.println("Invalid number of guests.");
            return;
        }

        if (!isRoomAvailableForUpdate(roomId, checkIn, checkOut, reservation)) {
            System.out.println("Room is already reserved for those dates.");
            return;
        }

        reservation.setGuestId(guestId);
        reservation.setRoomId(roomId);
        reservation.setCheckInDate(checkIn);
        reservation.setCheckOutDate(checkOut);
        reservation.setNumberOfGuests(count);
        saveReservations();
        System.out.println("Reservation updated successfully.");
    }

    private static void deleteReservation() {
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();
        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (hasPaymentsForReservation(id)) {
            System.out.println("Cannot delete a reservation with payment records.");
            return;
        }

        displayReservation(reservation);
        System.out.print("Confirm permanent deletion (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            reservations.remove(reservation);
            saveReservations();
            System.out.println("Reservation deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void cancelReservation() {
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();
        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Reservation is already cancelled.");
            return;
        }

        if (hasPaymentsForReservation(id)) {
            System.out.println("Resolve payment records before cancelling this reservation.");
            return;
        }

        System.out.print("Confirm cancellation (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            reservation.setStatus("Cancelled");
            saveReservations();
            System.out.println("Reservation cancelled.");
        } else {
            System.out.println("Cancellation aborted.");
        }
    }

    private static void viewReservationHistory() {
        int confirmed = 0, cancelled = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Confirmed")) confirmed++;
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) cancelled++;
        }

        System.out.println("\n========== RESERVATION HISTORY ==========");
        System.out.println("Total Records: " + reservations.size());
        System.out.println("Confirmed: " + confirmed);
        System.out.println("Cancelled: " + cancelled);

        for (Reservation reservation : reservations) displayReservation(reservation);
    }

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
            System.out.println("7. Return");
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
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private static void filterReservationsByStatus() {
        System.out.println("1. Confirmed");
        System.out.println("2. Cancelled");
        System.out.print("Select status: ");
        int choice = readInt();
        String status = choice == 1 ? "Confirmed" : choice == 2 ? "Cancelled" : null;

        if (status == null) {
            System.out.println("Invalid choice.");
            return;
        }

        ArrayList<Reservation> results = new ArrayList<>();
        for (Reservation reservation : reservations)
            if (reservation.getStatus().equalsIgnoreCase(status)) results.add(reservation);

        displayFilteredReservations(results, "Status: " + status);
    }

    private static void filterReservationsByGuest() {
        System.out.print("Enter Guest ID: ");
        String id = scanner.nextLine().trim();
        ArrayList<Reservation> results = new ArrayList<>();

        for (Reservation reservation : reservations)
            if (reservation.getGuestId().equalsIgnoreCase(id)) results.add(reservation);

        displayFilteredReservations(results, "Guest ID: " + id);
    }

    private static void filterReservationsByRoom() {
        System.out.print("Enter Room ID: ");
        String id = scanner.nextLine().trim();
        ArrayList<Reservation> results = new ArrayList<>();

        for (Reservation reservation : reservations)
            if (reservation.getRoomId().equalsIgnoreCase(id)) results.add(reservation);

        displayFilteredReservations(results, "Room ID: " + id);
    }

    private static void sortReservationsByCheckIn(boolean ascending) {
        ArrayList<Reservation> sorted = new ArrayList<>(reservations);
        Comparator<Reservation> comparator =
                Comparator.comparing(Reservation::getCheckInDate);

        if (!ascending) comparator = comparator.reversed();
        sorted.sort(comparator);

        displayFilteredReservations(sorted,
                ascending ? "Earliest Check-in First" : "Latest Check-in First");
    }

    private static void displayFilteredReservations(
            ArrayList<Reservation> results, String description) {
        System.out.println("\n" + description);
        System.out.println("Matching Records: " + results.size());

        if (results.isEmpty()) {
            System.out.println("No matching reservations.");
            return;
        }
        for (Reservation reservation : results) displayReservation(reservation);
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
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 12);
    }

    private static void registerPayment() {
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();
        Reservation reservation = findReservationById(id);

        if (reservation == null
                || reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Reservation not found or cancelled.");
            return;
        }

        if (findRoomById(reservation.getRoomId()) == null) {
            System.out.println("The room linked to this reservation could not be found.");
            return;
        }

        double total = calculateReservationCost(reservation);
        double paid = getTotalPaid(id);
        double balance = total - paid;

        displayReservationPaymentStatus(reservation);

        if (balance <= 0.001) {
            System.out.println("Reservation is already fully paid.");
            return;
        }

        System.out.print("Enter payment amount (KSh): ");
        double amount = readDouble();

        if (!Double.isFinite(amount) || amount <= 0 || amount > balance + 0.001) {
            System.out.println("Invalid amount or amount exceeds outstanding balance.");
            return;
        }

        String method = selectPaymentMethod();
        if (method == null) {
            System.out.println("Invalid payment method.");
            return;
        }

        String paymentId = "PAY" + nextPaymentNumber++;
        payments.add(new Payment(paymentId, id, LocalDate.now(), amount, method));
        savePayments();

        System.out.println("Payment recorded. Payment ID: " + paymentId);
        displayReservationPaymentStatus(reservation);
    }

    private static String selectPaymentMethod() {
        System.out.println("1. Cash");
        System.out.println("2. M-Pesa");
        System.out.println("3. Bank Transfer");
        System.out.println("4. Card");
        System.out.print("Select payment method: ");

        switch (readInt()) {
            case 1: return "Cash";
            case 2: return "M-Pesa";
            case 3: return "Bank Transfer";
            case 4: return "Card";
            default: return null;
        }
    }

    private static void viewAllPayments() {
        if (payments.isEmpty()) {
            System.out.println("No payment records found.");
            return;
        }
        for (Payment payment : payments) displayPayment(payment);
        System.out.println("Total Payment Records: " + payments.size());
    }

    private static void searchPaymentById() {
        System.out.print("Enter Payment ID: ");
        Payment payment = findPaymentById(scanner.nextLine().trim());
        if (payment == null) System.out.println("Payment not found.");
        else displayPayment(payment);
    }

    private static void searchPaymentsByReservation() {
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();
        int count = 0;

        for (Payment payment : payments) {
            if (payment.getReservationId().equalsIgnoreCase(id)) {
                displayPayment(payment);
                count++;
            }
        }

        if (count == 0) System.out.println("No payments found for that reservation.");
        else System.out.printf("Total Paid: KSh %.2f%n", getTotalPaid(id));
    }

    private static void viewReservationPaymentStatus() {
        System.out.print("Enter Reservation ID: ");
        Reservation reservation = findReservationById(scanner.nextLine().trim());
        if (reservation == null) System.out.println("Reservation not found.");
        else displayReservationPaymentStatus(reservation);
    }

    private static void updatePayment() {
        System.out.print("Enter Payment ID: ");
        Payment payment = findPaymentById(scanner.nextLine().trim());

        if (payment == null) {
            System.out.println("Payment not found.");
            return;
        }

        displayPayment(payment);
        Reservation reservation = findReservationById(payment.getReservationId());

        if (reservation == null || reservation.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Linked reservation cannot be found or is cancelled.");
            return;
        }

        System.out.print("Enter new payment date (YYYY-MM-DD): ");
        LocalDate date = readDate();
        if (date == null || date.isAfter(LocalDate.now())) {
            System.out.println("Invalid payment date.");
            return;
        }

        System.out.print("Enter new payment amount (KSh): ");
        double amount = readDouble();
        double otherPayments = getTotalPaid(payment.getReservationId()) - payment.getAmount();
        double allowed = calculateReservationCost(reservation) - otherPayments;

        if (!Double.isFinite(amount) || amount <= 0 || amount > allowed + 0.001) {
            System.out.printf("Invalid amount. Maximum permitted amount: KSh %.2f%n", allowed);
            return;
        }

        String method = selectPaymentMethod();
        if (method == null) {
            System.out.println("Invalid payment method.");
            return;
        }

        payment.setPaymentDate(date);
        payment.setAmount(amount);
        payment.setPaymentMethod(method);
        savePayments();

        System.out.println("Payment updated successfully.");
        displayPayment(payment);
        displayReservationPaymentStatus(reservation);
    }

    private static void deletePayment() {
        System.out.print("Enter Payment ID: ");
        Payment payment = findPaymentById(scanner.nextLine().trim());

        if (payment == null) {
            System.out.println("Payment not found.");
            return;
        }

        displayPayment(payment);
        System.out.print("Confirm payment deletion (yes/no): ");

        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            String reservationId = payment.getReservationId();
            payments.remove(payment);
            savePayments();
            System.out.println("Payment deleted successfully.");

            Reservation reservation = findReservationById(reservationId);
            if (reservation != null) displayReservationPaymentStatus(reservation);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void viewReservationPaymentHistory() {
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();
        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        ArrayList<Payment> history = new ArrayList<>();
        for (Payment payment : payments)
            if (payment.getReservationId().equalsIgnoreCase(id)) history.add(payment);

        history.sort(Comparator.comparing(Payment::getPaymentDate));
        System.out.println("Payment History for " + id);

        if (history.isEmpty()) System.out.println("No payment history found.");
        else for (Payment payment : history) displayPayment(payment);

        displayReservationPaymentStatus(reservation);
    }

    private static void filterPaymentsByMethod() {
        System.out.println("1. Cash");
        System.out.println("2. M-Pesa");
        System.out.println("3. Bank Transfer");
        System.out.println("4. Card");
        System.out.print("Select method: ");

        int choice = readInt();
        String method;

        switch (choice) {
            case 1: method = "Cash"; break;
            case 2: method = "M-Pesa"; break;
            case 3: method = "Bank Transfer"; break;
            case 4: method = "Card"; break;
            default:
                System.out.println("Invalid method.");
                return;
        }

        int count = 0;
        for (Payment payment : payments) {
            if (payment.getPaymentMethod().equalsIgnoreCase(method)) {
                displayPayment(payment);
                count++;
            }
        }
        System.out.println("Matching payment records: " + count);
    }

    private static void sortPaymentsByDate() {
        if (payments.isEmpty()) {
            System.out.println("No payment records found.");
            return;
        }

        System.out.println("1. Oldest First");
        System.out.println("2. Newest First");
        System.out.print("Select order: ");
        int choice = readInt();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice.");
            return;
        }

        ArrayList<Payment> sorted = new ArrayList<>(payments);
        Comparator<Payment> comparator = Comparator.comparing(Payment::getPaymentDate);
        if (choice == 2) comparator = comparator.reversed();
        sorted.sort(comparator);

        for (Payment payment : sorted) displayPayment(payment);
    }

    private static void viewRevenueAndOutstandingBalances() {
        double revenue = 0;
        double outstanding = 0;
        int active = 0, fullyPaid = 0;

        for (Payment payment : payments) revenue += payment.getAmount();

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;
            if (findRoomById(reservation.getRoomId()) == null) continue;

            double balance = Math.max(0,
                    calculateReservationCost(reservation)
                            - getTotalPaid(reservation.getReservationId()));
            outstanding += balance;
            active++;
            if (balance <= 0.001) fullyPaid++;
        }

        System.out.println("\n========== FINANCIAL SUMMARY ==========");
        System.out.printf("Total Revenue Collected: KSh %.2f%n", revenue);
        System.out.printf("Total Outstanding Balance: KSh %.2f%n", outstanding);
        System.out.println("Active Reservations: " + active);
        System.out.println("Fully Paid Reservations: " + fullyPaid);
        System.out.println("Unpaid or Partially Paid Reservations: " + (active - fullyPaid));
    }

    private static double calculateReservationCost(Reservation reservation) {
        Room room = findRoomById(reservation.getRoomId());
        if (room == null) return 0;

        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(), reservation.getCheckOutDate());

        return room.getPricePerNight() * nights;
    }

    private static void displayReservationPaymentStatus(Reservation reservation) {
        double total = calculateReservationCost(reservation);
        double paid = getTotalPaid(reservation.getReservationId());
        double balance = Math.max(0, total - paid);

        String status;
        if (paid <= 0.001) status = "Unpaid";
        else if (paid + 0.001 >= total) status = "Paid";
        else status = "Partially Paid";

        System.out.println("\n========== PAYMENT STATUS ==========");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.printf("Total Cost: KSh %.2f%n", total);
        System.out.printf("Amount Paid: KSh %.2f%n", paid);
        System.out.printf("Outstanding Balance: KSh %.2f%n", balance);
        System.out.println("Payment Status: " + status);
    }

    private static void displayPayment(Payment payment) {
        System.out.println("--------------------------------------");
        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Reservation ID: " + payment.getReservationId());
        System.out.println("Payment Date: " + payment.getPaymentDate());
        System.out.printf("Amount: KSh %.2f%n", payment.getAmount());
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("--------------------------------------");
    }

    private static Payment findPaymentById(String id) {
        for (Payment payment : payments)
            if (payment.getPaymentId().equalsIgnoreCase(id)) return payment;
        return null;
    }

    private static double getTotalPaid(String reservationId) {
        double total = 0;
        for (Payment payment : payments)
            if (payment.getReservationId().equalsIgnoreCase(reservationId))
                total += payment.getAmount();
        return total;
    }

    private static boolean hasPaymentsForReservation(String reservationId) {
        for (Payment payment : payments)
            if (payment.getReservationId().equalsIgnoreCase(reservationId)) return true;
        return false;
    }

    // ==================== FINANCIAL REPORTING ====================

    private static void reportsMenu() {
        int choice;
        do {
            System.out.println("\n========== FINANCIAL REPORTS ==========");
            System.out.println("1. Overall Financial Summary");
            System.out.println("2. Revenue by Payment Method");
            System.out.println("3. Monthly Revenue Report");
            System.out.println("4. Outstanding Balances Report");
            System.out.println("5. Reservation Payment Status Summary");
            System.out.println("6. Individual Reservation Financial Report");
            System.out.println("7. Export Financial Reports to Text File");
            System.out.println("8. Return to Main Menu");
            System.out.print("Enter choice: ");
            choice = readInt();

            switch (choice) {
                case 1: overallFinancialSummary(); break;
                case 2: revenueByPaymentMethod(); break;
                case 3: monthlyRevenueReport(); break;
                case 4: outstandingBalancesReport(); break;
                case 5: reservationPaymentStatusReport(); break;
                case 6: individualReservationFinancialReport(); break;
                case 7: exportFinancialReports(); break;
                case 8: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 8);
    }

    private static void overallFinancialSummary() {
        System.out.println("\n========== OVERALL FINANCIAL SUMMARY ==========");

        double revenue = calculateTotalRevenue();
        double outstanding = calculateTotalOutstanding();
        int active = 0, paidCount = 0, partialCount = 0, unpaidCount = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;
            if (findRoomById(reservation.getRoomId()) == null) continue;

            active++;
            String status = getPaymentStatus(reservation);

            if (status.equals("Paid")) paidCount++;
            else if (status.equals("Partially Paid")) partialCount++;
            else unpaidCount++;
        }

        System.out.printf("Total Revenue Collected: KSh %.2f%n", revenue);
        System.out.printf("Total Outstanding Balance: KSh %.2f%n", outstanding);
        System.out.println("Active Reservations: " + active);
        System.out.println("Fully Paid Reservations: " + paidCount);
        System.out.println("Partially Paid Reservations: " + partialCount);
        System.out.println("Unpaid Reservations: " + unpaidCount);
        System.out.println("Total Payment Records: " + payments.size());
    }

    private static void revenueByPaymentMethod() {
        System.out.println("\n========== REVENUE BY PAYMENT METHOD ==========");

        String[] methods = {"Cash", "M-Pesa", "Bank Transfer", "Card"};
        double grandTotal = 0;

        for (String method : methods) {
            double total = 0;
            int count = 0;

            for (Payment payment : payments) {
                if (payment.getPaymentMethod().equalsIgnoreCase(method)) {
                    total += payment.getAmount();
                    count++;
                }
            }

            System.out.printf("%-18s KSh %12.2f  (%d payments)%n",
                    method, total, count);
            grandTotal += total;
        }

        System.out.println("--------------------------------------");
        System.out.printf("Total Revenue: KSh %.2f%n", grandTotal);
    }

    private static void monthlyRevenueReport() {
        System.out.println("\n========== MONTHLY REVENUE REPORT ==========");

        if (payments.isEmpty()) {
            System.out.println("No payment records available.");
            return;
        }

        TreeMap<YearMonth, Double> monthlyTotals = new TreeMap<>();

        for (Payment payment : payments) {
            YearMonth month = YearMonth.from(payment.getPaymentDate());
            monthlyTotals.put(month,
                    monthlyTotals.getOrDefault(month, 0.0) + payment.getAmount());
        }

        double totalRevenue = 0;

        for (Map.Entry<YearMonth, Double> entry : monthlyTotals.entrySet()) {
            System.out.printf("%s : KSh %.2f%n",
                    entry.getKey(), entry.getValue());
            totalRevenue += entry.getValue();
        }

        System.out.println("--------------------------------------");
        System.out.printf("Total Revenue: KSh %.2f%n", totalRevenue);
    }

    private static void outstandingBalancesReport() {
        System.out.println("\n========== OUTSTANDING BALANCES REPORT ==========");

        double totalOutstanding = 0;
        int count = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;

            Room room = findRoomById(reservation.getRoomId());
            if (room == null) {
                System.out.println("Skipping " + reservation.getReservationId()
                        + ": linked room not found.");
                continue;
            }

            double total = calculateReservationCost(reservation);
            double paid = getTotalPaid(reservation.getReservationId());
            double balance = Math.max(0, total - paid);

            System.out.printf("%s | Total: KSh %.2f | Paid: KSh %.2f | Outstanding: KSh %.2f%n",
                    reservation.getReservationId(), total, paid, balance);

            totalOutstanding += balance;
            count++;
        }

        System.out.println("--------------------------------------");
        System.out.println("Reservations Included: " + count);
        System.out.printf("Total Outstanding: KSh %.2f%n", totalOutstanding);
    }

    private static void reservationPaymentStatusReport() {
        System.out.println("\n========== RESERVATION PAYMENT STATUS SUMMARY ==========");

        int paidCount = 0, partialCount = 0, unpaidCount = 0;
        double paidTotal = 0, outstandingTotal = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;
            if (findRoomById(reservation.getRoomId()) == null) continue;

            double paid = getTotalPaid(reservation.getReservationId());
            double total = calculateReservationCost(reservation);
            double outstanding = Math.max(0, total - paid);

            paidTotal += paid;
            outstandingTotal += outstanding;

            String status = getPaymentStatus(reservation);
            if (status.equals("Paid")) paidCount++;
            else if (status.equals("Partially Paid")) partialCount++;
            else unpaidCount++;
        }

        System.out.println("Fully Paid Reservations: " + paidCount);
        System.out.println("Partially Paid Reservations: " + partialCount);
        System.out.println("Unpaid Reservations: " + unpaidCount);
        System.out.printf("Payments Received for Active Reservations: KSh %.2f%n", paidTotal);
        System.out.printf("Outstanding Balance: KSh %.2f%n", outstandingTotal);
    }

    private static void individualReservationFinancialReport() {
        System.out.println("\n========== INDIVIDUAL RESERVATION FINANCIAL REPORT ==========");
        System.out.print("Enter Reservation ID: ");
        String id = scanner.nextLine().trim();

        Reservation reservation = findReservationById(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        Room room = findRoomById(reservation.getRoomId());
        Guest guest = findGuestById(reservation.getGuestId());

        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.println("Guest: " + (guest == null ? "Unknown" : guest.getFullName()));
        System.out.println("Room: " + (room == null ? "Unknown" : room.getRoomNumber()));
        System.out.println("Reservation Status: " + reservation.getStatus());

        if (room == null) {
            System.out.println("Cannot calculate the reservation cost because its room is missing.");
            return;
        }

        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(), reservation.getCheckOutDate());
        double total = calculateReservationCost(reservation);
        double paid = getTotalPaid(id);
        double outstanding = Math.max(0, total - paid);

        System.out.println("Number of Nights: " + nights);
        System.out.printf("Room Rate Per Night: KSh %.2f%n", room.getPricePerNight());
        System.out.printf("Total Reservation Cost: KSh %.2f%n", total);
        System.out.printf("Total Amount Paid: KSh %.2f%n", paid);
        System.out.printf("Outstanding Balance: KSh %.2f%n", outstanding);
        System.out.println("Payment Status: " + getPaymentStatus(reservation));

        System.out.println("\nPayment Transactions:");
        boolean found = false;

        for (Payment payment : payments) {
            if (payment.getReservationId().equalsIgnoreCase(id)) {
                displayPayment(payment);
                found = true;
            }
        }

        if (!found) System.out.println("No payments have been recorded.");
    }

    private static void exportFinancialReports() {
        System.out.println("\n========== EXPORT FINANCIAL REPORTS ==========");

        try {
            Files.createDirectories(Paths.get(REPORT_DIRECTORY));

            String report = buildFinancialReport();

            Files.writeString(Paths.get(REPORT_FILE), report);

            System.out.println("Financial report exported successfully.");
            System.out.println("File location: " + REPORT_FILE);
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }

    private static String buildFinancialReport() {
        StringBuilder report = new StringBuilder();

        report.append("============================================\n");
        report.append(" HOTEL RESERVATION MANAGEMENT SYSTEM\n");
        report.append(" FINANCIAL REPORT\n");
        report.append("============================================\n");
        report.append("Generated On: ").append(LocalDate.now()).append("\n\n");

        report.append("1. OVERALL FINANCIAL SUMMARY\n");
        report.append("--------------------------------------------\n");
        report.append(String.format("Total Revenue Collected: KSh %.2f%n",
                calculateTotalRevenue()));
        report.append(String.format("Total Outstanding Balance: KSh %.2f%n",
                calculateTotalOutstanding()));
        report.append("Total Payment Records: ").append(payments.size()).append("\n\n");

        report.append("2. REVENUE BY PAYMENT METHOD\n");
        report.append("--------------------------------------------\n");

        String[] methods = {"Cash", "M-Pesa", "Bank Transfer", "Card"};

        for (String method : methods) {
            double total = 0;
            int count = 0;

            for (Payment payment : payments) {
                if (payment.getPaymentMethod().equalsIgnoreCase(method)) {
                    total += payment.getAmount();
                    count++;
                }
            }

            report.append(String.format("%s: KSh %.2f (%d payments)%n",
                    method, total, count));
        }

        report.append("\n3. MONTHLY REVENUE\n");
        report.append("--------------------------------------------\n");

        TreeMap<YearMonth, Double> monthlyTotals = new TreeMap<>();

        for (Payment payment : payments) {
            YearMonth month = YearMonth.from(payment.getPaymentDate());
            monthlyTotals.put(month,
                    monthlyTotals.getOrDefault(month, 0.0) + payment.getAmount());
        }

        if (monthlyTotals.isEmpty()) {
            report.append("No monthly revenue records available.\n");
        } else {
            for (Map.Entry<YearMonth, Double> entry : monthlyTotals.entrySet()) {
                report.append(String.format("%s: KSh %.2f%n",
                        entry.getKey(), entry.getValue()));
            }
        }

        report.append("\n4. OUTSTANDING BALANCES\n");
        report.append("--------------------------------------------\n");

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;
            if (findRoomById(reservation.getRoomId()) == null) continue;

            double total = calculateReservationCost(reservation);
            double paid = getTotalPaid(reservation.getReservationId());
            double balance = Math.max(0, total - paid);

            report.append(String.format(
                    "%s | Total: KSh %.2f | Paid: KSh %.2f | Outstanding: KSh %.2f%n",
                    reservation.getReservationId(), total, paid, balance));
        }

        report.append("\n5. RESERVATION PAYMENT STATUS\n");
        report.append("--------------------------------------------\n");

        int paidCount = 0, partialCount = 0, unpaidCount = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;
            if (findRoomById(reservation.getRoomId()) == null) continue;

            String status = getPaymentStatus(reservation);
            if (status.equals("Paid")) paidCount++;
            else if (status.equals("Partially Paid")) partialCount++;
            else unpaidCount++;
        }

        report.append("Fully Paid: ").append(paidCount).append("\n");
        report.append("Partially Paid: ").append(partialCount).append("\n");
        report.append("Unpaid: ").append(unpaidCount).append("\n");

        report.append("\n6. PAYMENT TRANSACTIONS\n");
        report.append("--------------------------------------------\n");

        if (payments.isEmpty()) {
            report.append("No payment transactions recorded.\n");
        } else {
            for (Payment payment : payments) {
                report.append(String.format(
                        "%s | Reservation: %s | Date: %s | Amount: KSh %.2f | Method: %s%n",
                        payment.getPaymentId(),
                        payment.getReservationId(),
                        payment.getPaymentDate(),
                        payment.getAmount(),
                        payment.getPaymentMethod()));
            }
        }

        report.append("\n============================================\n");
        report.append(" END OF FINANCIAL REPORT\n");
        report.append("============================================\n");

        return report.toString();
    }

    private static double calculateTotalRevenue() {
        double total = 0;
        for (Payment payment : payments) total += payment.getAmount();
        return total;
    }

    private static double calculateTotalOutstanding() {
        double total = 0;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) continue;
            if (findRoomById(reservation.getRoomId()) == null) continue;

            total += Math.max(0,
                    calculateReservationCost(reservation)
                            - getTotalPaid(reservation.getReservationId()));
        }

        return total;
    }

    private static String getPaymentStatus(Reservation reservation) {
        double total = calculateReservationCost(reservation);
        double paid = getTotalPaid(reservation.getReservationId());

        if (paid <= 0.001) return "Unpaid";
        if (paid + 0.001 >= total) return "Paid";
        return "Partially Paid";
    }

    // ==================== SHARED HELPERS ====================

    private static Reservation findReservationById(String id) {
        for (Reservation reservation : reservations)
            if (reservation.getReservationId().equalsIgnoreCase(id)) return reservation;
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
                                           LocalDate checkIn, LocalDate checkOut) {
        for (Reservation existing : reservations) {
            if (existing.getRoomId().equalsIgnoreCase(roomId)
                    && !existing.getStatus().equalsIgnoreCase("Cancelled")) {
                boolean overlaps = checkIn.isBefore(existing.getCheckOutDate())
                        && checkOut.isAfter(existing.getCheckInDate());
                if (overlaps) return false;
            }
        }
        return true;
    }

    private static boolean isRoomAvailableForUpdate(String roomId,
            LocalDate checkIn, LocalDate checkOut, Reservation current) {
        for (Reservation existing : reservations) {
            if (existing.getReservationId().equalsIgnoreCase(current.getReservationId()))
                continue;

            if (existing.getRoomId().equalsIgnoreCase(roomId)
                    && !existing.getStatus().equalsIgnoreCase("Cancelled")) {
                boolean overlaps = checkIn.isBefore(existing.getCheckOutDate())
                        && checkOut.isAfter(existing.getCheckInDate());
                if (overlaps) return false;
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

    private static void saveGuests() { saveData(GUEST_FILE, guests); }
    private static void saveRooms() { saveData(ROOM_FILE, rooms); }
    private static void saveReservations() { saveData(RESERVATION_FILE, reservations); }
    private static void savePayments() { saveData(PAYMENT_FILE, payments); }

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
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            guests = (ArrayList<Guest>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading guests: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadRooms() {
        File file = new File(ROOM_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            rooms = (ArrayList<Room>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading rooms: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadReservations() {
        File file = new File(RESERVATION_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            reservations = (ArrayList<Reservation>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadPayments() {
        File file = new File(PAYMENT_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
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
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {}
        }
    }

    private static void updateNextRoomNumber() {
        for (Room room : rooms) {
            try {
                int number = Integer.parseInt(room.getRoomId().substring(1));
                nextRoomNumber = Math.max(nextRoomNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {}
        }
    }

    private static void updateNextReservationNumber() {
        for (Reservation reservation : reservations) {
            try {
                int number = Integer.parseInt(
                        reservation.getReservationId().substring(3));
                nextReservationNumber = Math.max(nextReservationNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {}
        }
    }

    private static void updateNextPaymentNumber() {
        for (Payment payment : payments) {
            try {
                int number = Integer.parseInt(payment.getPaymentId().substring(3));
                nextPaymentNumber = Math.max(nextPaymentNumber, number + 1);
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {}
        }
    }
}
