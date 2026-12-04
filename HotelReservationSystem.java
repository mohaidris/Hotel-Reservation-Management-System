
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

// ======================= GUEST CLASS =======================

class Guest implements Serializable {
    private static final long serialVersionUID = 1L;

    private String guestId;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String identificationNumber;

    public Guest(String guestId, String fullName, String phoneNumber,
                 String email, String identificationNumber) {
        this.guestId = guestId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.identificationNumber = identificationNumber;
    }

    public String getGuestId() {
        return guestId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }
}

// ======================= ROOM CLASS =======================

class Room implements Serializable {
    private static final long serialVersionUID = 1L;

    private String roomId;
    private String roomNumber;
    private String roomType;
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

    public String getRoomId() {
        return roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public String getStatus() {
        return status;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

// ======================= RESERVATION CLASS =======================

class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

    private String reservationId;
    private String guestId;
    private String roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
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

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestId() {
        return guestId;
    }

    public String getRoomId() {
        return roomId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public String getStatus() {
        return status;
    }
}

// ======================= MAIN SYSTEM =======================

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);

    private static ArrayList<Guest> guests = new ArrayList<>();
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Reservation> reservations = new ArrayList<>();

    private static final String DATA_DIRECTORY = "data";
    private static final String GUEST_FILE = DATA_DIRECTORY + "/guests.dat";
    private static final String ROOM_FILE = DATA_DIRECTORY + "/rooms.dat";
    private static final String RESERVATION_FILE =
            DATA_DIRECTORY + "/reservations.dat";

    private static int nextGuestNumber = 1001;
    private static int nextRoomNumber = 1001;
    private static int nextReservationNumber = 1001;

    // ======================= MAIN METHOD =======================

    public static void main(String[] args) {

        createDataDirectory();

        loadGuests();
        loadRooms();
        loadReservations();

        System.out.println("==========================================");
        System.out.println("     HOTEL RESERVATION MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        mainMenu();
    }

    // ======================= DATA DIRECTORY =======================

    private static void createDataDirectory() {
        File directory = new File(DATA_DIRECTORY);

        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    // ======================= MAIN MENU =======================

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
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    guestMenu();
                    break;

                case 2:
                    roomMenu();
                    break;

                case 3:
                    reservationMenu();
                    break;

                case 4:
                    System.out.println(
                            "Payment Management will be implemented in a later commit.");
                    break;

                case 5:
                    System.out.println(
                            "Reports will be implemented in a later commit.");
                    break;

                case 6:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);
    }

    // ======================= GUEST MENU =======================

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
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    registerGuest();
                    break;
                case 2:
                    viewAllGuests();
                    break;
                case 3:
                    searchGuest();
                    break;
                case 4:
                    updateGuest();
                    break;
                case 5:
                    deleteGuest();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);
    }

    // ======================= GUEST REGISTRATION =======================

    private static void registerGuest() {

        System.out.println("\n========== REGISTER GUEST ==========");

        String guestId = "G" + nextGuestNumber++;

        System.out.println("Guest ID: " + guestId);

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine().trim();

        System.out.print("Enter email address: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter identification number: ");
        String identificationNumber = scanner.nextLine().trim();

        if (fullName.isEmpty() || phoneNumber.isEmpty()
                || email.isEmpty() || identificationNumber.isEmpty()) {
            System.out.println("All fields are required.");
            nextGuestNumber--;
            return;
        }

        for (Guest guest : guests) {
            if (guest.getIdentificationNumber()
                    .equalsIgnoreCase(identificationNumber)) {
                System.out.println("A guest with that identification number already exists.");
                nextGuestNumber--;
                return;
            }
        }

        Guest guest = new Guest(
                guestId, fullName, phoneNumber, email, identificationNumber
        );

        guests.add(guest);
        saveGuests();

        System.out.println("Guest registered successfully.");
    }

    // ======================= VIEW GUESTS =======================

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

    private static void displayGuest(Guest guest) {

        System.out.println("----------------------------------");
        System.out.println("Guest ID: " + guest.getGuestId());
        System.out.println("Full Name: " + guest.getFullName());
        System.out.println("Phone Number: " + guest.getPhoneNumber());
        System.out.println("Email: " + guest.getEmail());
        System.out.println("Identification Number: "
                + guest.getIdentificationNumber());
    }

    // ======================= SEARCH GUEST =======================

    private static void searchGuest() {

        System.out.println("\n========== SEARCH GUEST ==========");
        System.out.print("Enter Guest ID: ");

        String guestId = scanner.nextLine().trim();

        Guest guest = findGuestById(guestId);

        if (guest == null) {
            System.out.println("Guest not found.");
        } else {
            displayGuest(guest);
        }
    }

    // ======================= UPDATE GUEST =======================

    private static void updateGuest() {

        System.out.println("\n========== UPDATE GUEST ==========");
        System.out.print("Enter Guest ID: ");

        String guestId = scanner.nextLine().trim();

        Guest guest = findGuestById(guestId);

        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        displayGuest(guest);

        System.out.print("Enter new full name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Enter new phone number: ");
        String phoneNumber = scanner.nextLine().trim();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter new identification number: ");
        String identificationNumber = scanner.nextLine().trim();

        if (fullName.isEmpty() || phoneNumber.isEmpty()
                || email.isEmpty() || identificationNumber.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        for (Guest existing : guests) {
            if (!existing.getGuestId().equals(guestId)
                    && existing.getIdentificationNumber()
                    .equalsIgnoreCase(identificationNumber)) {
                System.out.println("That identification number is already registered.");
                return;
            }
        }

        guest.setFullName(fullName);
        guest.setPhoneNumber(phoneNumber);
        guest.setEmail(email);
        guest.setIdentificationNumber(identificationNumber);

        saveGuests();

        System.out.println("Guest updated successfully.");
    }

    // ======================= DELETE GUEST =======================

    private static void deleteGuest() {

        System.out.println("\n========== DELETE GUEST ==========");
        System.out.print("Enter Guest ID: ");

        String guestId = scanner.nextLine().trim();

        Guest guest = findGuestById(guestId);

        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        displayGuest(guest);

        // Prevent deletion when the guest has reservations.
        for (Reservation reservation : reservations) {
            if (reservation.getGuestId().equalsIgnoreCase(guestId)) {
                System.out.println(
                        "This guest has reservation records and cannot be deleted.");
                return;
            }
        }

        System.out.print("Are you sure you want to delete this guest? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {
            guests.remove(guest);
            saveGuests();
            System.out.println("Guest deleted successfully.");
        } else {
            System.out.println("Guest deletion cancelled.");
        }
    }

    // ======================= ROOM MENU =======================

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
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    registerRoom();
                    break;
                case 2:
                    viewAllRooms();
                    break;
                case 3:
                    searchRoom();
                    break;
                case 4:
                    updateRoom();
                    break;
                case 5:
                    deleteRoom();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);
    }

    // ======================= ROOM REGISTRATION =======================

    private static void registerRoom() {

        System.out.println("\n========== REGISTER ROOM ==========");

        String roomId = "R" + nextRoomNumber++;

        System.out.println("Room ID: " + roomId);

        System.out.print("Enter room number: ");
        String roomNumber = scanner.nextLine().trim();

        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                System.out.println("Room number already exists.");
                nextRoomNumber--;
                return;
            }
        }

        System.out.print("Enter room type: ");
        String roomType = scanner.nextLine().trim();

        System.out.print("Enter room capacity: ");
        int capacity = readInt();

        System.out.print("Enter price per night (KSh): ");
        double pricePerNight = readDouble();

        if (roomNumber.isEmpty() || roomType.isEmpty()
                || capacity <= 0 || pricePerNight <= 0) {
            System.out.println("Please provide valid room details.");
            nextRoomNumber--;
            return;
        }

        Room room = new Room(
                roomId, roomNumber, roomType,
                capacity, pricePerNight, "Available"
        );

        rooms.add(room);
        saveRooms();

        System.out.println("Room registered successfully.");
    }

    // ======================= VIEW ROOMS =======================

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

    private static void displayRoom(Room room) {

        System.out.println("----------------------------------");
        System.out.println("Room ID: " + room.getRoomId());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Capacity: " + room.getCapacity());
        System.out.println("Price Per Night: KSh "
                + room.getPricePerNight());
        System.out.println("Status: " + room.getStatus());
    }

    // ======================= SEARCH ROOM =======================

    private static void searchRoom() {

        System.out.println("\n========== SEARCH ROOM ==========");
        System.out.print("Enter Room ID: ");

        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found.");
        } else {
            displayRoom(room);
        }
    }

    // ======================= UPDATE ROOM =======================

    private static void updateRoom() {

        System.out.println("\n========== UPDATE ROOM ==========");
        System.out.print("Enter Room ID: ");

        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        displayRoom(room);

        System.out.print("Enter new room number: ");
        String roomNumber = scanner.nextLine().trim();

        System.out.print("Enter new room type: ");
        String roomType = scanner.nextLine().trim();

        System.out.print("Enter new room capacity: ");
        int capacity = readInt();

        System.out.print("Enter new price per night (KSh): ");
        double pricePerNight = readDouble();

        System.out.print("Enter new status (Available/Occupied/Maintenance): ");
        String status = scanner.nextLine().trim();

        if (roomNumber.isEmpty() || roomType.isEmpty()
                || capacity <= 0 || pricePerNight <= 0
                || status.isEmpty()) {
            System.out.println("Please provide valid room details.");
            return;
        }

        if (roomNumberExists(roomNumber, room)) {
            System.out.println("Another room already uses that room number.");
            return;
        }

        room.setRoomNumber(roomNumber);
        room.setRoomType(roomType);
        room.setCapacity(capacity);
        room.setPricePerNight(pricePerNight);
        room.setStatus(status);

        saveRooms();

        System.out.println("Room updated successfully.");
    }

    private static boolean roomNumberExists(String roomNumber, Room currentRoom) {

        for (Room room : rooms) {
            if (room != currentRoom
                    && room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                return true;
            }
        }

        return false;
    }

    // ======================= DELETE ROOM =======================

    private static void deleteRoom() {

        System.out.println("\n========== DELETE ROOM ==========");
        System.out.print("Enter Room ID: ");

        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        displayRoom(room);

        for (Reservation reservation : reservations) {
            if (reservation.getRoomId().equalsIgnoreCase(roomId)) {
                System.out.println(
                        "This room has reservation records and cannot be deleted.");
                return;
            }
        }

        System.out.print("Are you sure you want to delete this room? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {
            rooms.remove(room);
            saveRooms();
            System.out.println("Room deleted successfully.");
        } else {
            System.out.println("Room deletion cancelled.");
        }
    }

    // ======================= RESERVATION MENU =======================

    private static void reservationMenu() {

        int choice;

        do {
            System.out.println("\n========== RESERVATION MANAGEMENT ==========");
            System.out.println("1. Register Reservation");
            System.out.println("2. View All Reservations");
            System.out.println("3. Return to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    registerReservation();
                    break;
                case 2:
                    viewAllReservations();
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    // ======================= REGISTER RESERVATION =======================

    private static void registerReservation() {

        System.out.println("\n========== REGISTER RESERVATION ==========");

        if (guests.isEmpty()) {
            System.out.println("No guests registered. Register a guest first.");
            return;
        }

        if (rooms.isEmpty()) {
            System.out.println("No rooms registered. Register a room first.");
            return;
        }

        String reservationId = "RES" + nextReservationNumber++;

        System.out.println("Reservation ID: " + reservationId);

        // Select guest
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine().trim();

        Guest guest = findGuestById(guestId);

        if (guest == null) {
            System.out.println("Guest not found. Reservation cancelled.");
            nextReservationNumber--;
            return;
        }

        System.out.println("Guest selected: " + guest.getFullName());

        // Select room
        System.out.print("Enter Room ID: ");
        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found. Reservation cancelled.");
            nextReservationNumber--;
            return;
        }

        if (!room.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("This room is not marked as available.");
            nextReservationNumber--;
            return;
        }

        displayRoom(room);

        // Check-in date
        System.out.print("Enter check-in date (YYYY-MM-DD): ");
        LocalDate checkInDate = readDate();

        if (checkInDate == null) {
            System.out.println("Invalid check-in date. Reservation cancelled.");
            nextReservationNumber--;
            return;
        }

        if (checkInDate.isBefore(LocalDate.now())) {
            System.out.println("Check-in date cannot be in the past.");
            nextReservationNumber--;
            return;
        }

        // Check-out date
        System.out.print("Enter check-out date (YYYY-MM-DD): ");
        LocalDate checkOutDate = readDate();

        if (checkOutDate == null) {
            System.out.println("Invalid check-out date. Reservation cancelled.");
            nextReservationNumber--;
            return;
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            System.out.println("Check-out date must be after check-in date.");
            nextReservationNumber--;
            return;
        }

        // Number of guests
        System.out.print("Enter number of guests: ");
        int numberOfGuests = readInt();

        if (numberOfGuests <= 0 || numberOfGuests > room.getCapacity()) {
            System.out.println(
                    "Number of guests must be between 1 and the room capacity ("
                            + room.getCapacity() + ").");
            nextReservationNumber--;
            return;
        }

        // Check date availability
        if (!isRoomAvailable(roomId, checkInDate, checkOutDate)) {
            System.out.println(
                    "The selected room already has a reservation during those dates.");
            nextReservationNumber--;
            return;
        }

        Reservation reservation = new Reservation(
                reservationId,
                guestId,
                roomId,
                checkInDate,
                checkOutDate,
                numberOfGuests,
                "Confirmed"
        );

        reservations.add(reservation);
        saveReservations();

        System.out.println("\nReservation registered successfully.");
        displayReservation(reservation);
    }

    // ======================= CHECK ROOM AVAILABILITY =======================

    private static boolean isRoomAvailable(
            String roomId, LocalDate checkIn, LocalDate checkOut) {

        for (Reservation reservation : reservations) {

            if (!reservation.getRoomId().equalsIgnoreCase(roomId)) {
                continue;
            }

            if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
                continue;
            }

            boolean datesOverlap =
                    checkIn.isBefore(reservation.getCheckOutDate())
                    && checkOut.isAfter(reservation.getCheckInDate());

            if (datesOverlap) {
                return false;
            }
        }

        return true;
    }

    // ======================= VIEW RESERVATIONS =======================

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

    private static void displayReservation(Reservation reservation) {

        Guest guest = findGuestById(reservation.getGuestId());
        Room room = findRoomById(reservation.getRoomId());

        System.out.println("------------------------------------------");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.println("Guest ID: " + reservation.getGuestId());
        System.out.println("Guest Name: "
                + (guest != null ? guest.getFullName() : "Unknown"));
        System.out.println("Room ID: " + reservation.getRoomId());
        System.out.println("Room Number: "
                + (room != null ? room.getRoomNumber() : "Unknown"));
        System.out.println("Check-in Date: " + reservation.getCheckInDate());
        System.out.println("Check-out Date: " + reservation.getCheckOutDate());
        System.out.println("Number of Guests: " + reservation.getNumberOfGuests());
        System.out.println("Status: " + reservation.getStatus());
    }

    // ======================= FIND RECORDS =======================

    private static Guest findGuestById(String guestId) {

        for (Guest guest : guests) {
            if (guest.getGuestId().equalsIgnoreCase(guestId)) {
                return guest;
            }
        }

        return null;
    }

    private static Room findRoomById(String roomId) {

        for (Room room : rooms) {
            if (room.getRoomId().equalsIgnoreCase(roomId)) {
                return room;
            }
        }

        return null;
    }

    // ======================= INPUT HELPERS =======================

    private static int readInt() {

        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    private static double readDouble() {

        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.print("Enter a valid amount: ");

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

    // ======================= SAVE DATA =======================

    private static void saveGuests() {

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(GUEST_FILE))) {

            output.writeObject(guests);

        } catch (IOException e) {
            System.out.println("Error saving guest records: " + e.getMessage());
        }
    }

    private static void saveRooms() {

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(ROOM_FILE))) {

            output.writeObject(rooms);

        } catch (IOException e) {
            System.out.println("Error saving room records: " + e.getMessage());
        }
    }

    private static void saveReservations() {

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(RESERVATION_FILE))) {

            output.writeObject(reservations);

        } catch (IOException e) {
            System.out.println("Error saving reservation records: "
                    + e.getMessage());
        }
    }

    // ======================= LOAD DATA =======================

    @SuppressWarnings("unchecked")
    private static void loadGuests() {

        File file = new File(GUEST_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            guests = (ArrayList<Guest>) input.readObject();

            for (Guest guest : guests) {
                try {
                    int number = Integer.parseInt(
                            guest.getGuestId().substring(1));

                    nextGuestNumber = Math.max(nextGuestNumber, number + 1);

                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    // Ignore incorrectly formatted IDs.
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading guest records: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadRooms() {

        File file = new File(ROOM_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            rooms = (ArrayList<Room>) input.readObject();

            for (Room room : rooms) {
                try {
                    int number = Integer.parseInt(
                            room.getRoomId().substring(1));

                    nextRoomNumber = Math.max(nextRoomNumber, number + 1);

                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    // Ignore incorrectly formatted IDs.
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading room records: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadReservations() {

        File file = new File(RESERVATION_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            reservations = (ArrayList<Reservation>) input.readObject();

            for (Reservation reservation : reservations) {
                try {
                    String id = reservation.getReservationId();

                    int number = Integer.parseInt(id.substring(3));

                    nextReservationNumber =
                            Math.max(nextReservationNumber, number + 1);

                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    // Ignore incorrectly formatted IDs.
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading reservation records: "
                    + e.getMessage());
        }
    }
}
