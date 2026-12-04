
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// ==================== GUEST CLASS ====================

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

    public void displayGuest() {
        System.out.println("-----------------------------------");
        System.out.println("Guest ID: " + guestId);
        System.out.println("Full Name: " + fullName);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("National ID/Passport: " + identificationNumber);
        System.out.println("-----------------------------------");
    }
}

// ==================== ROOM CLASS ====================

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

    public void displayRoom() {
        System.out.println("-----------------------------------");
        System.out.println("Room ID: " + roomId);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Capacity: " + capacity + " guest(s)");
        System.out.printf("Price Per Night: KSh %.2f%n", pricePerNight);
        System.out.println("Status: " + status);
        System.out.println("-----------------------------------");
    }
}

// ==================== MAIN SYSTEM ====================

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ArrayList<Guest> guests = new ArrayList<>();
    private static final ArrayList<Room> rooms = new ArrayList<>();

    private static final String DATA_DIRECTORY = "data";
    private static final String GUEST_FILE = DATA_DIRECTORY + "/guests.dat";
    private static final String ROOM_FILE = DATA_DIRECTORY + "/rooms.dat";

    private static int nextGuestNumber = 1001;
    private static int nextRoomNumber = 1001;

    public static void main(String[] args) {

        loadGuests();
        loadRooms();

        System.out.println("======================================");
        System.out.println(" HOTEL RESERVATION MANAGEMENT SYSTEM");
        System.out.println("======================================");

        int choice;

        do {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Guest Management");
            System.out.println("2. Room Management");
            System.out.println("3. Reservation Management");
            System.out.println("4. Payment Management");
            System.out.println("5. Reports");
            System.out.println("6. Exit");

            choice = readInteger("Enter your choice: ");

            switch (choice) {
                case 1:
                    guestManagement();
                    break;
                case 2:
                    roomManagement();
                    break;
                case 3:
                    System.out.println("Reservation Management will be implemented in a future commit.");
                    break;
                case 4:
                    System.out.println("Payment Management will be implemented in a future commit.");
                    break;
                case 5:
                    System.out.println("Reports will be implemented in a future commit.");
                    break;
                case 6:
                    saveGuests();
                    saveRooms();
                    System.out.println("Thank you for using the Hotel Reservation Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }

    // ==================== GUEST MANAGEMENT ====================

    private static void guestManagement() {

        int choice;

        do {
            System.out.println("\n========== GUEST MANAGEMENT ==========");
            System.out.println("1. Register Guest");
            System.out.println("2. View All Guests");
            System.out.println("3. Search Guest");
            System.out.println("4. Update Guest");
            System.out.println("5. Delete Guest");
            System.out.println("6. Return to Main Menu");

            choice = readInteger("Enter your choice: ");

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
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }

    private static void registerGuest() {

        System.out.println("\n========== GUEST REGISTRATION ==========");

        String fullName = readValidName();
        String phoneNumber = readValidPhone();
        String email = readValidEmail();
        String identificationNumber = readUniqueIdentification();

        String guestId = "G" + nextGuestNumber++;

        Guest guest = new Guest(
                guestId, fullName, phoneNumber, email, identificationNumber
        );

        guests.add(guest);
        saveGuests();

        System.out.println("\nGuest registered successfully!");
        System.out.println("Assigned Guest ID: " + guestId);
    }

    private static void updateGuest() {

        System.out.println("\n========== UPDATE GUEST ==========");

        if (guests.isEmpty()) {
            System.out.println("No guests are registered yet.");
            return;
        }

        System.out.print("Enter Guest ID to update: ");
        String guestId = scanner.nextLine().trim();

        Guest guest = findGuestById(guestId);

        if (guest == null) {
            System.out.println("Guest not found. Please check the Guest ID.");
            return;
        }

        System.out.println("\nCurrent guest details:");
        guest.displayGuest();

        System.out.println("\nEnter the new guest details.");

        String fullName = readValidName();
        String phoneNumber = readValidPhone();
        String email = readValidEmail();
        String identificationNumber = readUniqueIdentificationForUpdate(guest);

        guest.setFullName(fullName);
        guest.setPhoneNumber(phoneNumber);
        guest.setEmail(email);
        guest.setIdentificationNumber(identificationNumber);

        saveGuests();

        System.out.println("\nGuest details updated successfully!");
        guest.displayGuest();
    }

    private static void deleteGuest() {

        System.out.println("\n========== DELETE GUEST ==========");

        if (guests.isEmpty()) {
            System.out.println("No guests are registered yet.");
            return;
        }

        System.out.print("Enter Guest ID to delete: ");
        String guestId = scanner.nextLine().trim();

        Guest guest = findGuestById(guestId);

        if (guest == null) {
            System.out.println("Guest not found. Please check the Guest ID.");
            return;
        }

        guest.displayGuest();

        System.out.print("Are you sure you want to delete this guest? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {
            guests.remove(guest);
            saveGuests();
            System.out.println("Guest deleted successfully!");
        } else if (confirmation.equalsIgnoreCase("N")) {
            System.out.println("Guest deletion cancelled.");
        } else {
            System.out.println("Invalid confirmation. Guest was not deleted.");
        }
    }

    private static Guest findGuestById(String guestId) {

        for (Guest guest : guests) {
            if (guest.getGuestId().equalsIgnoreCase(guestId)) {
                return guest;
            }
        }

        return null;
    }

    private static void viewAllGuests() {

        System.out.println("\n========== REGISTERED GUESTS ==========");

        if (guests.isEmpty()) {
            System.out.println("No guests have been registered yet.");
            return;
        }

        for (Guest guest : guests) {
            guest.displayGuest();
        }

        System.out.println("Total registered guests: " + guests.size());
    }

    private static void searchGuest() {

        System.out.println("\n========== SEARCH GUEST ==========");
        System.out.println("Search using Guest ID, name, phone number, or National ID/Passport.");

        System.out.print("Enter your search term: ");
        String searchTerm = scanner.nextLine().trim();

        if (searchTerm.isEmpty()) {
            System.out.println("Search term cannot be empty.");
            return;
        }

        ArrayList<Guest> matchingGuests = new ArrayList<>();

        for (Guest guest : guests) {

            if (guest.getGuestId().equalsIgnoreCase(searchTerm)
                    || guest.getFullName().toLowerCase().contains(searchTerm.toLowerCase())
                    || guest.getPhoneNumber().contains(searchTerm)
                    || guest.getIdentificationNumber().equalsIgnoreCase(searchTerm)) {

                matchingGuests.add(guest);
            }
        }

        if (matchingGuests.isEmpty()) {
            System.out.println("No matching guest found.");
        } else {
            System.out.println("\nSearch results:");

            for (Guest guest : matchingGuests) {
                guest.displayGuest();
            }

            System.out.println("Matching guests found: " + matchingGuests.size());
        }
    }

    private static String readValidName() {

        while (true) {
            System.out.print("Enter full name: ");
            String name = scanner.nextLine().trim();

            if (!name.isEmpty() && name.matches("[\\p{L} .'-]+")) {
                return name;
            }

            System.out.println("Invalid name. Please enter a valid full name.");
        }
    }

    private static String readValidPhone() {

        while (true) {
            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine().trim();

            if (phone.matches("\\+?[0-9]{7,15}")) {
                return phone;
            }

            System.out.println("Invalid phone number. Enter 7-15 digits, optionally starting with +.");
        }
    }

    private static String readValidEmail() {

        while (true) {
            System.out.print("Enter email address: ");
            String email = scanner.nextLine().trim();

            if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid email address. Please try again.");
        }
    }

    private static String readUniqueIdentification() {

        while (true) {
            System.out.print("Enter National ID/Passport number: ");
            String identification = scanner.nextLine().trim();

            if (identification.isEmpty()) {
                System.out.println("Identification number cannot be empty.");
                continue;
            }

            if (identificationExists(identification)) {
                System.out.println("A guest with this identification number already exists.");
                continue;
            }

            return identification;
        }
    }

    private static String readUniqueIdentificationForUpdate(Guest currentGuest) {

        while (true) {
            System.out.print("Enter National ID/Passport number: ");
            String identification = scanner.nextLine().trim();

            if (identification.isEmpty()) {
                System.out.println("Identification number cannot be empty.");
                continue;
            }

            boolean duplicate = false;

            for (Guest guest : guests) {
                if (guest != currentGuest &&
                        guest.getIdentificationNumber().equalsIgnoreCase(identification)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Another guest already uses this identification number.");
                continue;
            }

            return identification;
        }
    }

    private static boolean identificationExists(String identificationNumber) {

        for (Guest guest : guests) {
            if (guest.getIdentificationNumber().equalsIgnoreCase(identificationNumber)) {
                return true;
            }
        }

        return false;
    }

    // ==================== ROOM MANAGEMENT ====================

    private static void roomManagement() {

        int choice;

        do {
            System.out.println("\n========== ROOM MANAGEMENT ==========");
            System.out.println("1. Register Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Search Room");
            System.out.println("4. Update Room");
            System.out.println("5. Delete Room");
            System.out.println("6. Return to Main Menu");

            choice = readInteger("Enter your choice: ");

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
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }

    private static void registerRoom() {

        System.out.println("\n========== ROOM REGISTRATION ==========");

        String roomNumber;

        while (true) {
            System.out.print("Enter room number: ");
            roomNumber = scanner.nextLine().trim();

            if (roomNumber.isEmpty()) {
                System.out.println("Room number cannot be empty.");
                continue;
            }

            if (roomNumberExists(roomNumber, null)) {
                System.out.println("This room number is already registered.");
                continue;
            }

            break;
        }

        String roomType = readRoomType();

        int capacity;

        while (true) {
            capacity = readInteger("Enter room capacity: ");

            if (capacity > 0) {
                break;
            }

            System.out.println("Capacity must be greater than zero.");
        }

        double price;

        while (true) {
            price = readDouble("Enter price per night (KSh): ");

            if (price > 0) {
                break;
            }

            System.out.println("Room price must be greater than zero.");
        }

        String roomId = "R" + nextRoomNumber++;

        Room room = new Room(
                roomId, roomNumber, roomType, capacity, price, "Available"
        );

        rooms.add(room);
        saveRooms();

        System.out.println("\nRoom registered successfully!");
        System.out.println("Assigned Room ID: " + roomId);
        room.displayRoom();
    }

    private static String readRoomType() {

        while (true) {

            System.out.println("\nAvailable Room Types:");
            System.out.println("1. Single");
            System.out.println("2. Double");
            System.out.println("3. Twin");
            System.out.println("4. Deluxe");
            System.out.println("5. Suite");

            int choice = readInteger("Select room type: ");

            switch (choice) {
                case 1:
                    return "Single";
                case 2:
                    return "Double";
                case 3:
                    return "Twin";
                case 4:
                    return "Deluxe";
                case 5:
                    return "Suite";
                default:
                    System.out.println("Invalid room type. Please try again.");
            }
        }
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

    private static Room findRoomById(String roomId) {

        for (Room room : rooms) {
            if (room.getRoomId().equalsIgnoreCase(roomId)) {
                return room;
            }
        }

        return null;
    }

    // ==================== ROOM UPDATE ====================

    private static void updateRoom() {

        System.out.println("\n========== UPDATE ROOM ==========");

        if (rooms.isEmpty()) {
            System.out.println("No rooms have been registered yet.");
            return;
        }

        System.out.print("Enter Room ID to update: ");
        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found. Please check the Room ID.");
            return;
        }

        System.out.println("\nCurrent room details:");
        room.displayRoom();

        System.out.println("\nEnter the new room details.");

        String roomNumber;

        while (true) {
            System.out.print("Enter new room number: ");
            roomNumber = scanner.nextLine().trim();

            if (roomNumber.isEmpty()) {
                System.out.println("Room number cannot be empty.");
                continue;
            }

            if (roomNumberExists(roomNumber, room)) {
                System.out.println("This room number is already assigned to another room.");
                continue;
            }

            break;
        }

        String roomType = readRoomType();

        int capacity;

        while (true) {
            capacity = readInteger("Enter new room capacity: ");

            if (capacity > 0) {
                break;
            }

            System.out.println("Capacity must be greater than zero.");
        }

        double price;

        while (true) {
            price = readDouble("Enter new price per night (KSh): ");

            if (price > 0) {
                break;
            }

            System.out.println("Room price must be greater than zero.");
        }

        room.setRoomNumber(roomNumber);
        room.setRoomType(roomType);
        room.setCapacity(capacity);
        room.setPricePerNight(price);

        saveRooms();

        System.out.println("\nRoom details updated successfully!");
        room.displayRoom();
    }

    // ==================== ROOM DELETION ====================

    private static void deleteRoom() {

        System.out.println("\n========== DELETE ROOM ==========");

        if (rooms.isEmpty()) {
            System.out.println("No rooms have been registered yet.");
            return;
        }

        System.out.print("Enter Room ID to delete: ");
        String roomId = scanner.nextLine().trim();

        Room room = findRoomById(roomId);

        if (room == null) {
            System.out.println("Room not found. Please check the Room ID.");
            return;
        }

        System.out.println("\nRoom details:");
        room.displayRoom();

        System.out.print("Are you sure you want to delete this room? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {

            rooms.remove(room);
            saveRooms();

            System.out.println("\nRoom deleted successfully!");

        } else if (confirmation.equalsIgnoreCase("N")) {

            System.out.println("Room deletion cancelled.");

        } else {

            System.out.println("Invalid confirmation. Room was not deleted.");
        }
    }

    private static void viewAllRooms() {

        System.out.println("\n========== REGISTERED ROOMS ==========");

        if (rooms.isEmpty()) {
            System.out.println("No rooms have been registered yet.");
            return;
        }

        for (Room room : rooms) {
            room.displayRoom();
        }

        System.out.println("Total registered rooms: " + rooms.size());
    }

    // ==================== ROOM SEARCH ====================

    private static void searchRoom() {

        System.out.println("\n========== SEARCH ROOM ==========");
        System.out.println("1. Search by Room ID");
        System.out.println("2. Search by Room Number");
        System.out.println("3. Search by Room Type");
        System.out.println("4. Search by Room Status");

        int choice = readInteger("Select search option: ");

        if (rooms.isEmpty()) {
            System.out.println("No rooms have been registered yet.");
            return;
        }

        ArrayList<Room> matchingRooms = new ArrayList<>();

        switch (choice) {

            case 1:
                System.out.print("Enter Room ID: ");
                String roomId = scanner.nextLine().trim();

                for (Room room : rooms) {
                    if (room.getRoomId().equalsIgnoreCase(roomId)) {
                        matchingRooms.add(room);
                    }
                }
                break;

            case 2:
                System.out.print("Enter Room Number: ");
                String roomNumber = scanner.nextLine().trim();

                for (Room room : rooms) {
                    if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                        matchingRooms.add(room);
                    }
                }
                break;

            case 3:
                System.out.println("Room Types: Single, Double, Twin, Deluxe, Suite");
                System.out.print("Enter Room Type: ");
                String roomType = scanner.nextLine().trim();

                for (Room room : rooms) {
                    if (room.getRoomType().equalsIgnoreCase(roomType)) {
                        matchingRooms.add(room);
                    }
                }
                break;

            case 4:
                System.out.println("Room Status: Available, Occupied");
                System.out.print("Enter Room Status: ");
                String status = scanner.nextLine().trim();

                for (Room room : rooms) {
                    if (room.getStatus().equalsIgnoreCase(status)) {
                        matchingRooms.add(room);
                    }
                }
                break;

            default:
                System.out.println("Invalid search option.");
                return;
        }

        if (matchingRooms.isEmpty()) {
            System.out.println("\nNo matching rooms found.");
        } else {
            System.out.println("\n========== SEARCH RESULTS ==========");

            for (Room room : matchingRooms) {
                room.displayRoom();
            }

            System.out.println("Matching rooms found: " + matchingRooms.size());
        }
    }

    // ==================== DATA STORAGE ====================

    private static void saveGuests() {

        try {
            File directory = new File(DATA_DIRECTORY);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(GUEST_FILE))) {

                output.writeObject(guests);
            }

        } catch (IOException e) {
            System.out.println("Error saving guest records: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadGuests() {

        File file = new File(GUEST_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            ArrayList<Guest> savedGuests =
                    (ArrayList<Guest>) input.readObject();

            guests.clear();
            guests.addAll(savedGuests);

            for (Guest guest : guests) {
                try {
                    int guestNumber = Integer.parseInt(
                            guest.getGuestId().substring(1)
                    );

                    if (guestNumber >= nextGuestNumber) {
                        nextGuestNumber = guestNumber + 1;
                    }

                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    System.out.println("Warning: An invalid guest ID was found.");
                }
            }

            System.out.println("Guest records loaded successfully.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading guest records: " + e.getMessage());
        }
    }

    private static void saveRooms() {

        try {
            File directory = new File(DATA_DIRECTORY);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(ROOM_FILE))) {

                output.writeObject(rooms);
            }

        } catch (IOException e) {
            System.out.println("Error saving room records: " + e.getMessage());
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

            ArrayList<Room> savedRooms =
                    (ArrayList<Room>) input.readObject();

            rooms.clear();
            rooms.addAll(savedRooms);

            for (Room room : rooms) {
                try {
                    int roomNumber = Integer.parseInt(
                            room.getRoomId().substring(1)
                    );

                    if (roomNumber >= nextRoomNumber) {
                        nextRoomNumber = roomNumber + 1;
                    }

                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    System.out.println("Warning: An invalid room ID was found.");
                }
            }

            System.out.println("Room records loaded successfully.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading room records: " + e.getMessage());
        }
    }

    // ==================== INPUT VALIDATION ====================

    private static int readInteger(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid finite amount.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
