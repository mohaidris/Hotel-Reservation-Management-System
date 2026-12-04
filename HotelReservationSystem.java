
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.regex.Pattern;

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
    public void setFullName(String v) { fullName = v; }
    public void setPhoneNumber(String v) { phoneNumber = v; }
    public void setEmail(String v) { email = v; }
    public void setIdentificationNumber(String v) { identificationNumber = v; }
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
    public void setRoomNumber(String v) { roomNumber = v; }
    public void setRoomType(String v) { roomType = v; }
    public void setCapacity(int v) { capacity = v; }
    public void setPricePerNight(double v) { pricePerNight = v; }
    public void setStatus(String v) { status = v; }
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
    public void setGuestId(String v) { guestId = v; }
    public void setRoomId(String v) { roomId = v; }
    public void setCheckInDate(LocalDate v) { checkInDate = v; }
    public void setCheckOutDate(LocalDate v) { checkOutDate = v; }
    public void setNumberOfGuests(int v) { numberOfGuests = v; }
    public void setStatus(String v) { status = v; }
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
    public void setPaymentDate(LocalDate v) { paymentDate = v; }
    public void setAmount(double v) { amount = v; }
    public void setPaymentMethod(String v) { paymentMethod = v; }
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

    private static final String[] PAYMENT_METHODS =
            {"Cash", "M-Pesa", "Bank Transfer", "Card"};

    private static final String[] ROOM_STATUSES =
            {"Available", "Occupied", "Maintenance"};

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
        try {
            Files.createDirectories(Paths.get(DATA_DIRECTORY));
            Files.createDirectories(Paths.get(REPORT_DIRECTORY));
        } catch (IOException e) {
            System.out.println("Could not create application directories: " + e.getMessage());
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

        if (!validGuestDetails(name, phone, email, identification, null)) return;

        String id = "G" + nextGuestNumber;
        Guest guest = new Guest(id, name, normalizePhone(phone),
                email.toLowerCase(Locale.ROOT), identification);

        guests.add(guest);
        if (saveGuests()) {
            nextGuestNumber++;
            System.out.println("Guest registered successfully. Guest ID: " + id);
        } else {
            guests.remove(guest);
            System.out.println("Guest registration was not saved.");
        }
    }

    private static boolean validGuestDetails(String name, String phone,
                                             String email, String identification,
                                             String excludedGuestId) {
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()
                || identification.isEmpty()) {
            System.out.println("All guest fields are required.");
            return false;
        }

        if (!name.matches("[\\p{L}][\\p{L} .'-]{1,79}")) {
            System.out.println("Enter a valid full name using letters, spaces, apostrophes, periods or hyphens.");
            return false;
        }

        if (!isValidPhone(phone)) {
            System.out.println("Invalid phone number. Use a Kenyan or international number.");
            System.out.println("Examples: 0712345678, 0112345678, +254712345678, +447911123456");
            return false;
        }

        if (!isValidEmail(email)) {
            System.out.println("Invalid email address.");
            return false;
        }

        if (identification.length() < 3 || identification.length() > 40) {
            System.out.println("Identification number must contain between 3 and 40 characters.");
            return false;
        }

        for (Guest existing : guests) {
            if (excludedGuestId != null
                    && existing.getGuestId().equalsIgnoreCase(excludedGuestId)) {
                continue;
            }

            if (existing.getIdentificationNumber().equalsIgnoreCase(identification)) {
                System.out.println("That identification number already exists.");
                return false;
            }

            if (existing.getEmail().equalsIgnoreCase(email)) {
                System.out.println("That email address is already registered.");
                return false;
            }

            if (normalizePhone(existing.getPhoneNumber())
                    .equalsIgnoreCase(normalizePhone(phone))) {
                System.out.println("That phone number is already registered.");
                return false;
            }
        }

        return true;
    }

    private static boolean isValidEmail(String email) {
        return email.length() <= 254
                && Pattern.matches(
                "^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$",
                email);
    }

    private static boolean isValidPhone(String phone) {
        String cleaned = phone.replaceAll("[\\s()-]", "");

        // Kenyan local mobile formats.
        if (cleaned.matches("0[17][0-9]{8}")) return true;

        // Kenyan international mobile format.
        if (cleaned.matches("\\+254[17][0-9]{8}")) return true;

        // General international E.164-style number.
        // Starts with +, has a non-zero country code and 8-15 digits total.
        return cleaned.matches("\\+[1-9][0-9]{7,14}");
    }

    private static String normalizePhone(String phone) {
        return phone.replaceAll("[\\s()-]", "");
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

        if (!validGuestDetails(name, phone, email, identification, guest.getGuestId())) return;

        String oldName = guest.getFullName();
        String oldPhone = guest.getPhoneNumber();
        String oldEmail = guest.getEmail();
        String oldIdentification = guest.getIdentificationNumber();

        guest.setFullName(name);
        guest.setPhoneNumber(normalizePhone(phone));
        guest.setEmail(email.toLowerCase(Locale.ROOT));
        guest.setIdentificationNumber(identification);

        if (saveGuests()) {
            System.out.println("Guest updated successfully.");
        } else {
            guest.setFullName(oldName);
            guest.setPhoneNumber(oldPhone);
            guest.setEmail(oldEmail);
            guest.setIdentificationNumber(oldIdentification);
            System.out.println("Update was rolled back because saving failed.");
        }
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
            if (saveGuests()) {
                System.out.println("Guest deleted.");
            } else {
                guests.add(guest);
                System.out.println("Deletion rolled back because saving failed.");
            }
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
        System.out.println("\n========== REGISTER ROOM ==========");
        System.out.print("Enter room number: ");
        String number = scanner.nextLine().trim();

        if (number.isEmpty()) {
            System.out.println("Room number is required.");
            return;
        }

        if (findRoomByNumber(number) != null) {
            System.out.println("Room number already exists.");
            return;
        }

        System.out.print("Enter room type: ");
        String type = scanner.nextLine().trim();
        System.out.print("Enter room capacity: ");
        int capacity = readInt();
        System.out.print("Enter price per night (KSh): ");
        double price = readDouble();

        if (!validRoomDetails(number, type, capacity, price, "Available")) return;

        String id = "R" + nextRoomNumber;
        Room room = new Room(id, number, type, capacity, price, "Available");
        rooms.add(room);

        if (saveRooms()) {
            nextRoomNumber++;
            System.out.println("Room registered successfully. Room ID: " + id);
        } else {
            rooms.remove(room);
            System.out.println("Room registration was not saved.");
        }
    }

    private static boolean validRoomDetails(String number, String type,
                                            int capacity, double price,
                                            String status) {
        if (number == null || number.trim().isEmpty()
                || type == null || type.trim().isEmpty()) {
            System.out.println("Room number and room type are required.");
            return false;
        }

        if (capacity <= 0) {
            System.out.println("Room capacity must be greater than zero.");
            return false;
        }

        if (!Double.isFinite(price) || price <= 0) {
            System.out.println("Room price must be a finite positive amount.");
            return false;
        }

        if (!isValidRoomStatus(status)) {
            System.out.println("Status must be Available, Occupied or Maintenance.");
            return false;
        }

        return true;
    }

    private static boolean isValidRoomStatus(String status) {
        for (String valid : ROOM_STATUSES)
            if (valid.equalsIgnoreCase(status)) return true;
        return false;
    }

    private static String normalizeRoomStatus(String status) {
        for (String valid : ROOM_STATUSES)
            if (valid.equalsIgnoreCase(status)) return valid;
        return status;
    }

    private static Room findRoomByNumber(String number) {
        for (Room room : rooms)
            if (room.getRoomNumber().equalsIgnoreCase(number)) return room;
        return null;
    }

    private static void viewAllRooms() {
        System.out.println("\n========== ALL ROOMS ==========");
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

        Room duplicate = findRoomByNumber(number);
        if (duplicate != null && !duplicate.getRoomId().equalsIgnoreCase(room.getRoomId())) {
            System.out.println("Another room uses that number.");
            return;
        }

        if (!validRoomDetails(number, type, capacity, price, status)) return;

        String oldNumber = room.getRoomNumber();
        String oldType = room.getRoomType();
        int oldCapacity = room.getCapacity();
        double oldPrice = room.getPricePerNight();
        String oldStatus = room.getStatus();

        room.setRoomNumber(number);
        room.setRoomType(type);
        room.setCapacity(capacity);
        room.setPricePerNight(price);
        room.setStatus(normalizeRoomStatus(status));

        if (saveRooms()) {
            System.out.println("Room updated successfully.");
        } else {
            room.setRoomNumber(oldNumber);
            room.setRoomType(oldType);
            room.setCapacity(oldCapacity);
            room.setPricePerNight(oldPrice);
            room.setStatus(oldStatus);
            System.out.println("Update was rolled back because saving failed.");
        }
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
            if (saveRooms()) {
                System.out.println("Room deleted successfully.");
            } else {
                rooms.add(room);
                System.out.println("Deletion rolled back because saving failed.");
            }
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

    // PART 2 CONTINUES BELOW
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
               case 8: filterAndSortReservations(); break;
               case 9: break;
               default: System.out.println("Invalid choice.");
           }
       } while (choice != 9);
   }

   private static void registerReservation() {
       System.out.println("\n========== REGISTER RESERVATION ==========");

       System.out.print("Enter Guest ID: ");
       String guestId = scanner.nextLine().trim();

       Guest guest = findGuestById(guestId);
       if (guest == null) {
           System.out.println("Guest does not exist.");
           return;
       }

       System.out.print("Enter Room ID: ");
       String roomId = scanner.nextLine().trim();

       Room room = findRoomById(roomId);
       if (room == null) {
           System.out.println("Room does not exist.");
           return;
       }

       if (!room.getStatus().equalsIgnoreCase("Available")) {
           System.out.println("The selected room is not available.");
           return;
       }

       System.out.print("Enter check-in date (YYYY-MM-DD): ");
       LocalDate checkIn = readDate();

       System.out.print("Enter check-out date (YYYY-MM-DD): ");
       LocalDate checkOut = readDate();

       System.out.print("Enter number of guests: ");
       int numberOfGuests = readInt();

       if (!validReservationDetails(
               guestId, roomId, checkIn, checkOut, numberOfGuests, null)) {
           return;
       }

       String id = "RES" + nextReservationNumber;

       Reservation reservation = new Reservation(
               id, guestId, roomId, checkIn, checkOut,
               numberOfGuests, "Confirmed");

       reservations.add(reservation);

       if (saveReservations()) {
           nextReservationNumber++;
           System.out.println("Reservation registered successfully.");
           System.out.println("Reservation ID: " + id);
       } else {
           reservations.remove(reservation);
           System.out.println("Reservation registration was not saved.");
       }
   }

   private static boolean validReservationDetails(
           String guestId,
           String roomId,
           LocalDate checkIn,
           LocalDate checkOut,
           int numberOfGuests,
           String excludedReservationId) {

       Guest guest = findGuestById(guestId);
       if (guest == null) {
           System.out.println("The selected guest does not exist.");
           return false;
       }

       Room room = findRoomById(roomId);
       if (room == null) {
           System.out.println("The selected room does not exist.");
           return false;
       }

       if (!room.getStatus().equalsIgnoreCase("Available")) {
           System.out.println("The selected room is not available.");
           return false;
       }

       if (checkIn == null || checkOut == null) {
           System.out.println("Both reservation dates are required.");
           return false;
       }

       if (checkIn.isBefore(LocalDate.now())) {
           System.out.println("Check-in date cannot be in the past.");
           return false;
       }

       if (!checkOut.isAfter(checkIn)) {
           System.out.println("Check-out date must be after check-in date.");
           return false;
       }

       if (numberOfGuests <= 0) {
           System.out.println("Number of guests must be greater than zero.");
           return false;
       }

       if (numberOfGuests > room.getCapacity()) {
           System.out.println("Number of guests exceeds room capacity of "
                   + room.getCapacity() + ".");
           return false;
       }

       for (Reservation existing : reservations) {
           if (excludedReservationId != null
                   && existing.getReservationId()
                   .equalsIgnoreCase(excludedReservationId)) {
               continue;
           }

           if (existing.getRoomId().equalsIgnoreCase(roomId)
                   && !existing.getStatus().equalsIgnoreCase("Cancelled")) {

               boolean overlaps =
                       checkIn.isBefore(existing.getCheckOutDate())
                       && checkOut.isAfter(existing.getCheckInDate());

               if (overlaps) {
                   System.out.println("The room already has a reservation "
                           + "during the selected dates.");
                   return false;
               }
           }
       }

       return true;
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
       System.out.print("Enter Reservation ID: ");
       String id = scanner.nextLine().trim();

       Reservation reservation = findReservationById(id);

       if (reservation == null) {
           System.out.println("Reservation not found.");
           return;
       }

       if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
           System.out.println("Cancelled reservations cannot be updated.");
           return;
       }

       if (hasPaymentsForReservation(id)) {
           System.out.println("This reservation has payment records.");
           System.out.println("Reservations with payments cannot be updated.");
           return;
       }

       displayReservation(reservation);

       System.out.print("Enter new Guest ID: ");
       String guestId = scanner.nextLine().trim();

       System.out.print("Enter new Room ID: ");
       String roomId = scanner.nextLine().trim();

       System.out.print("Enter new check-in date (YYYY-MM-DD): ");
       LocalDate checkIn = readDate();

       System.out.print("Enter new check-out date (YYYY-MM-DD): ");
       LocalDate checkOut = readDate();

       System.out.print("Enter new number of guests: ");
       int numberOfGuests = readInt();

       if (!validReservationDetails(
               guestId, roomId, checkIn, checkOut,
               numberOfGuests, reservation.getReservationId())) {
           return;
       }

       String oldGuestId = reservation.getGuestId();
       String oldRoomId = reservation.getRoomId();
       LocalDate oldCheckIn = reservation.getCheckInDate();
       LocalDate oldCheckOut = reservation.getCheckOutDate();
       int oldNumberOfGuests = reservation.getNumberOfGuests();

       reservation.setGuestId(guestId);
       reservation.setRoomId(roomId);
       reservation.setCheckInDate(checkIn);
       reservation.setCheckOutDate(checkOut);
       reservation.setNumberOfGuests(numberOfGuests);

       if (saveReservations()) {
           System.out.println("Reservation updated successfully.");
       } else {
           reservation.setGuestId(oldGuestId);
           reservation.setRoomId(oldRoomId);
           reservation.setCheckInDate(oldCheckIn);
           reservation.setCheckOutDate(oldCheckOut);
           reservation.setNumberOfGuests(oldNumberOfGuests);

           System.out.println("Update was rolled back because saving failed.");
       }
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

           if (saveReservations()) {
               System.out.println("Reservation permanently deleted.");
           } else {
               reservations.add(reservation);
               System.out.println("Deletion rolled back because saving failed.");
           }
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
           System.out.println("This reservation is already cancelled.");
           return;
       }

       if (hasPaymentsForReservation(id)) {
           System.out.println("Cannot cancel a reservation with payment records.");
           return;
       }

       displayReservation(reservation);

       System.out.print("Confirm cancellation (yes/no): ");

       if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
           reservation.setStatus("Cancelled");

           if (saveReservations()) {
               System.out.println("Reservation cancelled successfully.");
           } else {
               reservation.setStatus("Confirmed");
               System.out.println("Cancellation rolled back because saving failed.");
           }
       } else {
           System.out.println("Cancellation aborted.");
       }
   }

   private static void viewReservationHistory() {
       System.out.println("\n========== RESERVATION HISTORY ==========");

       if (reservations.isEmpty()) {
           System.out.println("No reservation history found.");
           return;
       }

       int confirmed = 0;
       int cancelled = 0;

       for (Reservation reservation : reservations) {
           displayReservation(reservation);

           if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
               cancelled++;
           } else {
               confirmed++;
           }
       }

       System.out.println("\n========== HISTORY SUMMARY ==========");
       System.out.println("Total reservations: " + reservations.size());
       System.out.println("Confirmed reservations: " + confirmed);
       System.out.println("Cancelled reservations: " + cancelled);
   }

   private static void filterAndSortReservations() {
       if (reservations.isEmpty()) {
           System.out.println("No reservations available.");
           return;
       }

       System.out.println("\n========== FILTER AND SORT RESERVATIONS ==========");
       System.out.println("1. Filter by Status");
       System.out.println("2. Filter by Guest ID");
       System.out.println("3. Filter by Room ID");
       System.out.println("4. Sort by Check-in Date (Ascending)");
       System.out.println("5. Sort by Check-in Date (Descending)");
       System.out.println("6. View All");
       System.out.print("Enter choice: ");

       int choice = readInt();

       ArrayList<Reservation> results = new ArrayList<>(reservations);

       switch (choice) {
           case 1:
               System.out.print("Enter status (Confirmed/Cancelled): ");
               String status = scanner.nextLine().trim();

               if (!status.equalsIgnoreCase("Confirmed")
                       && !status.equalsIgnoreCase("Cancelled")) {
                   System.out.println("Invalid reservation status.");
                   return;
               }

               results.removeIf(r ->
                       !r.getStatus().equalsIgnoreCase(status));
               break;

           case 2:
               System.out.print("Enter Guest ID: ");
               String guestId = scanner.nextLine().trim();

               results.removeIf(r ->
                       !r.getGuestId().equalsIgnoreCase(guestId));
               break;

           case 3:
               System.out.print("Enter Room ID: ");
               String roomId = scanner.nextLine().trim();

               results.removeIf(r ->
                       !r.getRoomId().equalsIgnoreCase(roomId));
               break;

           case 4:
               results.sort(Comparator.comparing(
                       Reservation::getCheckInDate));
               break;

           case 5:
               results.sort(Comparator.comparing(
                       Reservation::getCheckInDate).reversed());
               break;

           case 6:
               break;

           default:
               System.out.println("Invalid choice.");
               return;
       }

       if (results.isEmpty()) {
           System.out.println("No matching reservations found.");
           return;
       }

       System.out.println("\n========== RESULTS ==========");
       for (Reservation reservation : results) {
           displayReservation(reservation);
       }

       System.out.println("Matching reservations: " + results.size());
   }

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
       System.out.println("Guest Name: "
               + (guest == null ? "Unknown guest" : guest.getFullName()));
       System.out.println("Room ID: " + reservation.getRoomId());
       System.out.println("Room Number: "
               + (room == null ? "Unknown room" : room.getRoomNumber()));
       System.out.println("Check-in Date: " + reservation.getCheckInDate());
       System.out.println("Check-out Date: " + reservation.getCheckOutDate());
       System.out.println("Number of Guests: " + reservation.getNumberOfGuests());
       System.out.println("Status: " + reservation.getStatus());

       if (room != null
               && reservation.getCheckInDate() != null
               && reservation.getCheckOutDate() != null
               && reservation.getCheckOutDate()
               .isAfter(reservation.getCheckInDate())) {

           long nights = ChronoUnit.DAYS.between(
                   reservation.getCheckInDate(),
                   reservation.getCheckOutDate());

           double totalCost = room.getPricePerNight() * nights;

           System.out.printf("Estimated Total Cost: KSh %.2f%n", totalCost);
       }

       System.out.println("--------------------------------------");
   }

   // ==================== END RESERVATION MANAGEMENT ====================
      // ==================== PAYMENT MANAGEMENT ====================

   private static void paymentMenu() {
       int choice;

       do {
           System.out.println("\n========== PAYMENT MANAGEMENT ==========");
           System.out.println("1. Register Payment");
           System.out.println("2. View All Payments");
           System.out.println("3. Search Payment");
           System.out.println("4. Update Payment");
           System.out.println("5. Delete Payment");
           System.out.println("6. View Reservation Payment Status");
           System.out.println("7. View Reservation Payment History");
           System.out.println("8. Filter and Sort Payments");
           System.out.println("9. Return to Main Menu");
           System.out.print("Enter choice: ");

           choice = readInt();

           switch (choice) {
               case 1: registerPayment(); break;
               case 2: viewAllPayments(); break;
               case 3: searchPayment(); break;
               case 4: updatePayment(); break;
               case 5: deletePayment(); break;
               case 6: viewReservationPaymentStatus(); break;
               case 7: viewReservationPaymentHistory(); break;
               case 8: filterAndSortPayments(); break;
               case 9: break;
               default: System.out.println("Invalid choice.");
           }

       } while (choice != 9);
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
           System.out.println("Cannot make payments for a cancelled reservation.");
           return;
       }

       double totalCost = calculateReservationCost(reservation);

       if (!Double.isFinite(totalCost) || totalCost <= 0) {
           System.out.println("Unable to calculate a valid reservation cost.");
           return;
       }

       double totalPaid = getTotalPaid(reservationId);
       double balance = totalCost - totalPaid;

       if (balance <= 0.009) {
           System.out.println("This reservation has already been fully paid.");
           return;
       }

       System.out.printf("Total reservation cost: KSh %.2f%n", totalCost);
       System.out.printf("Amount already paid: KSh %.2f%n", totalPaid);
       System.out.printf("Outstanding balance: KSh %.2f%n", balance);

       System.out.print("Enter payment date (YYYY-MM-DD): ");
       LocalDate paymentDate = readDate();

       if (paymentDate == null) {
           System.out.println("Invalid payment date.");
           return;
       }

       if (paymentDate.isAfter(LocalDate.now())) {
           System.out.println("Payment date cannot be in the future.");
           return;
       }

       System.out.print("Enter payment amount (KSh): ");
       double amount = readDouble();

       if (!Double.isFinite(amount) || amount <= 0) {
           System.out.println("Payment amount must be a finite positive value.");
           return;
       }

       if (amount > balance + 0.009) {
           System.out.println("Payment cannot exceed the outstanding balance.");
           return;
       }

       System.out.println("Payment methods:");
       for (int i = 0; i < PAYMENT_METHODS.length; i++) {
           System.out.println((i + 1) + ". " + PAYMENT_METHODS[i]);
       }

       System.out.print("Select payment method: ");
       int methodChoice = readInt();

       if (methodChoice < 1 || methodChoice > PAYMENT_METHODS.length) {
           System.out.println("Invalid payment method.");
           return;
       }

       String method = PAYMENT_METHODS[methodChoice - 1];

       String paymentId = "PAY" + nextPaymentNumber;

       Payment payment = new Payment(
               paymentId,
               reservationId,
               paymentDate,
               amount,
               method
       );

       payments.add(payment);

       if (savePayments()) {
           nextPaymentNumber++;

           System.out.println("Payment registered successfully.");
           System.out.println("Payment ID: " + paymentId);

           double newTotalPaid = getTotalPaid(reservationId);
           double newBalance = Math.max(0, totalCost - newTotalPaid);

           System.out.printf("Total paid: KSh %.2f%n", newTotalPaid);
           System.out.printf("Remaining balance: KSh %.2f%n", newBalance);
           System.out.println("Payment status: " + getPaymentStatus(reservationId));

       } else {
           payments.remove(payment);
           System.out.println("Payment registration was not saved.");
       }
   }

   private static double calculateReservationCost(Reservation reservation) {
       if (reservation == null
               || reservation.getCheckInDate() == null
               || reservation.getCheckOutDate() == null) {
           return 0;
       }

       Room room = findRoomById(reservation.getRoomId());

       if (room == null) {
           return 0;
       }

       long nights = ChronoUnit.DAYS.between(
               reservation.getCheckInDate(),
               reservation.getCheckOutDate()
       );

       if (nights <= 0) {
           return 0;
       }

       return room.getPricePerNight() * nights;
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

   private static String getPaymentStatus(String reservationId) {
       Reservation reservation = findReservationById(reservationId);

       if (reservation == null) {
           return "Reservation Not Found";
       }

       double totalCost = calculateReservationCost(reservation);
       double totalPaid = getTotalPaid(reservationId);

       if (totalPaid <= 0.009) {
           return "Unpaid";
       }

       if (totalPaid >= totalCost - 0.009) {
           return "Paid";
       }

       return "Partially Paid";
   }

   private static void viewAllPayments() {
       System.out.println("\n========== ALL PAYMENTS ==========");

       if (payments.isEmpty()) {
           System.out.println("No payment records found.");
           return;
       }

       for (Payment payment : payments) {
           displayPayment(payment);
       }

       System.out.println("Total payment records: " + payments.size());
   }

   private static void displayPayment(Payment payment) {
       System.out.println("--------------------------------------");
       System.out.println("Payment ID: " + payment.getPaymentId());
       System.out.println("Reservation ID: " + payment.getReservationId());
       System.out.println("Payment Date: " + payment.getPaymentDate());
       System.out.printf("Amount: KSh %.2f%n", payment.getAmount());
       System.out.println("Payment Method: " + payment.getPaymentMethod());

       Reservation reservation =
               findReservationById(payment.getReservationId());

       if (reservation != null) {
           System.out.println("Reservation Payment Status: "
                   + getPaymentStatus(payment.getReservationId()));
       } else {
           System.out.println("Reservation Payment Status: Unknown reservation");
       }

       System.out.println("--------------------------------------");
   }

   private static void searchPayment() {
       System.out.println("\n========== SEARCH PAYMENT ==========");
       System.out.println("1. Search by Payment ID");
       System.out.println("2. Search by Reservation ID");
       System.out.print("Enter choice: ");

       int choice = readInt();

       if (choice == 1) {
           System.out.print("Enter Payment ID: ");
           String id = scanner.nextLine().trim();

           Payment payment = findPaymentById(id);

           if (payment == null) {
               System.out.println("Payment not found.");
           } else {
               displayPayment(payment);
           }

       } else if (choice == 2) {
           System.out.print("Enter Reservation ID: ");
           String reservationId = scanner.nextLine().trim();

           boolean found = false;

           for (Payment payment : payments) {
               if (payment.getReservationId()
                       .equalsIgnoreCase(reservationId)) {
                   displayPayment(payment);
                   found = true;
               }
           }

           if (!found) {
               System.out.println("No payments found for that reservation.");
           }

       } else {
           System.out.println("Invalid choice.");
       }
   }

   private static Payment findPaymentById(String id) {
       for (Payment payment : payments) {
           if (payment.getPaymentId().equalsIgnoreCase(id)) {
               return payment;
           }
       }

       return null;
   }

   private static void updatePayment() {
       System.out.print("Enter Payment ID: ");
       String id = scanner.nextLine().trim();

       Payment payment = findPaymentById(id);

       if (payment == null) {
           System.out.println("Payment not found.");
           return;
       }

       Reservation reservation =
               findReservationById(payment.getReservationId());

       if (reservation == null) {
           System.out.println("The related reservation no longer exists.");
           return;
       }

       displayPayment(payment);

       System.out.print("Enter new payment date (YYYY-MM-DD): ");
       LocalDate newDate = readDate();

       if (newDate == null || newDate.isAfter(LocalDate.now())) {
           System.out.println("Enter a valid payment date that is not in the future.");
           return;
       }

       System.out.print("Enter new payment amount (KSh): ");
       double newAmount = readDouble();

       if (!Double.isFinite(newAmount) || newAmount <= 0) {
           System.out.println("Payment amount must be a finite positive value.");
           return;
       }

       double totalCost = calculateReservationCost(reservation);
       double otherPayments = getTotalPaid(payment.getReservationId())
               - payment.getAmount();

       double remainingLimit = totalCost - otherPayments;

       if (newAmount > remainingLimit + 0.009) {
           System.out.printf(
                   "The amount exceeds the allowed limit of KSh %.2f.%n",
                   remainingLimit
           );
           return;
       }

       System.out.println("Payment methods:");

       for (int i = 0; i < PAYMENT_METHODS.length; i++) {
           System.out.println((i + 1) + ". " + PAYMENT_METHODS[i]);
       }

       System.out.print("Select new payment method: ");
       int methodChoice = readInt();

       if (methodChoice < 1 || methodChoice > PAYMENT_METHODS.length) {
           System.out.println("Invalid payment method.");
           return;
       }

       LocalDate oldDate = payment.getPaymentDate();
       double oldAmount = payment.getAmount();
       String oldMethod = payment.getPaymentMethod();

       payment.setPaymentDate(newDate);
       payment.setAmount(newAmount);
       payment.setPaymentMethod(PAYMENT_METHODS[methodChoice - 1]);

       if (savePayments()) {
           System.out.println("Payment updated successfully.");
           System.out.println("Updated payment status: "
                   + getPaymentStatus(payment.getReservationId()));
       } else {
           payment.setPaymentDate(oldDate);
           payment.setAmount(oldAmount);
           payment.setPaymentMethod(oldMethod);

           System.out.println("Payment update was rolled back because saving failed.");
       }
   }

   private static void deletePayment() {
       System.out.print("Enter Payment ID: ");
       String id = scanner.nextLine().trim();

       Payment payment = findPaymentById(id);

       if (payment == null) {
           System.out.println("Payment not found.");
           return;
       }

       displayPayment(payment);

       System.out.print("Confirm payment deletion (yes/no): ");

       if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
           payments.remove(payment);

           if (savePayments()) {
               System.out.println("Payment deleted successfully.");

               System.out.println("Updated reservation payment status: "
                       + getPaymentStatus(payment.getReservationId()));
           } else {
               payments.add(payment);
               System.out.println("Payment deletion was rolled back because saving failed.");
           }

       } else {
           System.out.println("Payment deletion cancelled.");
       }
   }

   private static void viewReservationPaymentStatus() {
       System.out.print("Enter Reservation ID: ");
       String reservationId = scanner.nextLine().trim();

       Reservation reservation = findReservationById(reservationId);

       if (reservation == null) {
           System.out.println("Reservation not found.");
           return;
       }

       double totalCost = calculateReservationCost(reservation);
       double totalPaid = getTotalPaid(reservationId);
       double balance = Math.max(0, totalCost - totalPaid);

       System.out.println("\n========== RESERVATION PAYMENT STATUS ==========");
       System.out.println("Reservation ID: " + reservationId);
       System.out.printf("Total reservation cost: KSh %.2f%n", totalCost);
       System.out.printf("Total amount paid: KSh %.2f%n", totalPaid);
       System.out.printf("Outstanding balance: KSh %.2f%n", balance);
       System.out.println("Payment status: " + getPaymentStatus(reservationId));
   }

   private static void viewReservationPaymentHistory() {
       System.out.print("Enter Reservation ID: ");
       String reservationId = scanner.nextLine().trim();

       Reservation reservation = findReservationById(reservationId);

       if (reservation == null) {
           System.out.println("Reservation not found.");
           return;
       }

       System.out.println("\n========== PAYMENT HISTORY ==========");
       System.out.println("Reservation ID: " + reservationId);

       boolean found = false;
       double total = 0;

       for (Payment payment : payments) {
           if (payment.getReservationId().equalsIgnoreCase(reservationId)) {
               displayPayment(payment);
               total += payment.getAmount();
               found = true;
           }
       }

       if (!found) {
           System.out.println("No payment history found.");
       }

       System.out.printf("Total paid: KSh %.2f%n", total);
       System.out.printf(
               "Outstanding balance: KSh %.2f%n",
               Math.max(0, calculateReservationCost(reservation) - total)
       );

       System.out.println("Payment status: " + getPaymentStatus(reservationId));
   }

   private static void filterAndSortPayments() {
       if (payments.isEmpty()) {
           System.out.println("No payment records available.");
           return;
       }

       System.out.println("\n========== FILTER AND SORT PAYMENTS ==========");
       System.out.println("1. Filter by Payment Method");
       System.out.println("2. Sort by Payment Date (Ascending)");
       System.out.println("3. Sort by Payment Date (Descending)");
       System.out.println("4. View All");
       System.out.print("Enter choice: ");

       int choice = readInt();

       ArrayList<Payment> results = new ArrayList<>(payments);

       switch (choice) {
           case 1:
               System.out.println("Payment methods:");

               for (int i = 0; i < PAYMENT_METHODS.length; i++) {
                   System.out.println((i + 1) + ". " + PAYMENT_METHODS[i]);
               }

               System.out.print("Select payment method: ");
               int methodChoice = readInt();

               if (methodChoice < 1 || methodChoice > PAYMENT_METHODS.length) {
                   System.out.println("Invalid payment method.");
                   return;
               }

               String method = PAYMENT_METHODS[methodChoice - 1];

               results.removeIf(payment ->
                       !payment.getPaymentMethod().equalsIgnoreCase(method));
               break;

           case 2:
               results.sort(Comparator.comparing(Payment::getPaymentDate));
               break;

           case 3:
               results.sort(
                       Comparator.comparing(Payment::getPaymentDate).reversed()
               );
               break;

           case 4:
               break;

           default:
               System.out.println("Invalid choice.");
               return;
       }

       if (results.isEmpty()) {
           System.out.println("No matching payments found.");
           return;
       }

       for (Payment payment : results) {
           displayPayment(payment);
       }

       System.out.println("Matching payment records: " + results.size());
   }

   // ==================== END PAYMENT MANAGEMENT ====================
      // ==================== FINANCIAL REPORTS ====================

   private static void reportsMenu() {
       int choice;

       do {
           System.out.println("\n========== REPORTS ==========");
           System.out.println("1. Overall Financial Summary");
           System.out.println("2. Revenue by Payment Method");
           System.out.println("3. Monthly Revenue Report");
           System.out.println("4. Outstanding Balances Report");
           System.out.println("5. Reservation Payment Status Summary");
           System.out.println("6. Individual Reservation Financial Report");
           System.out.println("7. Export Financial Reports to Text File");
           System.out.println("8. System Data Integrity Check");
           System.out.println("9. Return to Main Menu");
           System.out.print("Enter choice: ");

           choice = readInt();

           switch (choice) {
               case 1: overallFinancialSummary(); break;
               case 2: revenueByPaymentMethod(); break;
               case 3: monthlyRevenueReport(); break;
               case 4: outstandingBalancesReport(); break;
               case 5: reservationPaymentStatusSummary(); break;
               case 6: individualReservationFinancialReport(); break;
               case 7: exportFinancialReports(); break;
               case 8: runDataIntegrityCheck(); break;
               case 9: break;
               default: System.out.println("Invalid choice.");
           }

       } while (choice != 9);
   }

   private static double calculateTotalRevenue() {
       double total = 0;

       for (Payment payment : payments) {
           if (Double.isFinite(payment.getAmount())) {
               total += payment.getAmount();
           }
       }

       return total;
   }

   private static double calculateTotalOutstanding() {
       double total = 0;

       for (Reservation reservation : reservations) {
           if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
               continue;
           }

           double cost = calculateReservationCost(reservation);
           double paid = getTotalPaid(reservation.getReservationId());

           if (Double.isFinite(cost) && Double.isFinite(paid)) {
               total += Math.max(0, cost - paid);
           }
       }

       return total;
   }

   private static void overallFinancialSummary() {
       System.out.println("\n========== OVERALL FINANCIAL SUMMARY ==========");

       double revenue = calculateTotalRevenue();
       double outstanding = calculateTotalOutstanding();

       int paidCount = 0;
       int partialCount = 0;
       int unpaidCount = 0;

       for (Reservation reservation : reservations) {
           if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
               continue;
           }

           String status = getPaymentStatus(reservation.getReservationId());

           if (status.equals("Paid")) {
               paidCount++;
           } else if (status.equals("Partially Paid")) {
               partialCount++;
           } else {
               unpaidCount++;
           }
       }

       System.out.printf("Total revenue received: KSh %.2f%n", revenue);
       System.out.printf("Total outstanding balance: KSh %.2f%n", outstanding);
       System.out.println("Total payment records: " + payments.size());
       System.out.println("Paid reservations: " + paidCount);
       System.out.println("Partially paid reservations: " + partialCount);
       System.out.println("Unpaid reservations: " + unpaidCount);
   }

   private static void revenueByPaymentMethod() {
       System.out.println("\n========== REVENUE BY PAYMENT METHOD ==========");

       double overallTotal = 0;

       for (String method : PAYMENT_METHODS) {
           double methodTotal = 0;
           int count = 0;

           for (Payment payment : payments) {
               if (payment.getPaymentMethod().equalsIgnoreCase(method)) {
                   methodTotal += payment.getAmount();
                   count++;
               }
           }

           System.out.printf("%-18s KSh %12.2f (%d payments)%n",
                   method, methodTotal, count);

           overallTotal += methodTotal;
       }

       System.out.println("--------------------------------------");
       System.out.printf("Total revenue: KSh %.2f%n", overallTotal);
   }

   private static void monthlyRevenueReport() {
       System.out.println("\n========== MONTHLY REVENUE REPORT ==========");

       if (payments.isEmpty()) {
           System.out.println("No payment records available.");
           return;
       }

       TreeMap<YearMonth, Double> monthlyTotals = new TreeMap<>();

       for (Payment payment : payments) {
           if (payment.getPaymentDate() == null) {
               continue;
           }

           YearMonth month = YearMonth.from(payment.getPaymentDate());

           monthlyTotals.put(
                   month,
                   monthlyTotals.getOrDefault(month, 0.0)
                           + payment.getAmount()
           );
       }

       if (monthlyTotals.isEmpty()) {
           System.out.println("No payments with valid dates were found.");
           return;
       }

       for (Map.Entry<YearMonth, Double> entry : monthlyTotals.entrySet()) {
           System.out.printf("%s : KSh %.2f%n",
                   entry.getKey(), entry.getValue());
       }

       System.out.println("--------------------------------------");
       System.out.printf("Total revenue: KSh %.2f%n", calculateTotalRevenue());
   }

   private static void outstandingBalancesReport() {
       System.out.println("\n========== OUTSTANDING BALANCES REPORT ==========");

       boolean found = false;
       double totalOutstanding = 0;

       for (Reservation reservation : reservations) {
           if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
               continue;
           }

           double cost = calculateReservationCost(reservation);
           double paid = getTotalPaid(reservation.getReservationId());
           double balance = Math.max(0, cost - paid);

           if (balance > 0.009) {
               found = true;
               totalOutstanding += balance;

               System.out.println("--------------------------------------");
               System.out.println("Reservation ID: "
                       + reservation.getReservationId());
               System.out.println("Guest ID: " + reservation.getGuestId());
               System.out.printf("Total cost: KSh %.2f%n", cost);
               System.out.printf("Amount paid: KSh %.2f%n", paid);
               System.out.printf("Outstanding: KSh %.2f%n", balance);
           }
       }

       if (!found) {
           System.out.println("There are no outstanding balances.");
       }

       System.out.println("--------------------------------------");
       System.out.printf("Total outstanding: KSh %.2f%n", totalOutstanding);
   }

   private static void reservationPaymentStatusSummary() {
       System.out.println("\n========== RESERVATION PAYMENT STATUS SUMMARY ==========");

       int paid = 0;
       int partial = 0;
       int unpaid = 0;
       int cancelled = 0;

       for (Reservation reservation : reservations) {
           if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
               cancelled++;
               continue;
           }

           String status = getPaymentStatus(reservation.getReservationId());

           switch (status) {
               case "Paid": paid++; break;
               case "Partially Paid": partial++; break;
               default: unpaid++;
           }
       }

       System.out.println("Fully paid reservations: " + paid);
       System.out.println("Partially paid reservations: " + partial);
       System.out.println("Unpaid reservations: " + unpaid);
       System.out.println("Cancelled reservations: " + cancelled);
       System.out.println("Total reservations: " + reservations.size());
   }

   private static void individualReservationFinancialReport() {
       System.out.print("Enter Reservation ID: ");
       String id = scanner.nextLine().trim();

       Reservation reservation = findReservationById(id);

       if (reservation == null) {
           System.out.println("Reservation not found.");
           return;
       }

       double cost = calculateReservationCost(reservation);
       double paid = getTotalPaid(id);
       double outstanding = Math.max(0, cost - paid);

       System.out.println("\n========== INDIVIDUAL FINANCIAL REPORT ==========");
       System.out.println("Reservation ID: " + id);
       System.out.println("Guest ID: " + reservation.getGuestId());
       System.out.println("Room ID: " + reservation.getRoomId());
       System.out.println("Reservation status: " + reservation.getStatus());
       System.out.printf("Total reservation cost: KSh %.2f%n", cost);
       System.out.printf("Total amount paid: KSh %.2f%n", paid);
       System.out.printf("Outstanding balance: KSh %.2f%n", outstanding);
       System.out.println("Payment status: " + getPaymentStatus(id));

       System.out.println("\nPayment transactions:");

       boolean found = false;

       for (Payment payment : payments) {
           if (payment.getReservationId().equalsIgnoreCase(id)) {
               displayPayment(payment);
               found = true;
           }
       }

       if (!found) {
           System.out.println("No payment transactions found.");
       }
   }

   private static String buildFinancialReport() {
       StringBuilder report = new StringBuilder();

       report.append("============================================\n");
       report.append(" HOTEL RESERVATION FINANCIAL REPORT\n");
       report.append("============================================\n");
       report.append("Generated: ").append(LocalDate.now()).append("\n\n");

       report.append("OVERALL FINANCIAL SUMMARY\n");
       report.append("--------------------------------------------\n");
       report.append(String.format(
               "Total revenue received: KSh %.2f%n",
               calculateTotalRevenue()
       ));
       report.append(String.format(
               "Total outstanding balance: KSh %.2f%n",
               calculateTotalOutstanding()
       ));
       report.append("Total payment records: ")
               .append(payments.size()).append("\n\n");

       report.append("REVENUE BY PAYMENT METHOD\n");
       report.append("--------------------------------------------\n");

       for (String method : PAYMENT_METHODS) {
           double total = 0;

           for (Payment payment : payments) {
               if (payment.getPaymentMethod().equalsIgnoreCase(method)) {
                   total += payment.getAmount();
               }
           }

           report.append(String.format(
                   "%-18s KSh %.2f%n", method, total
           ));
       }

       report.append("\nMONTHLY REVENUE\n");
       report.append("--------------------------------------------\n");

       TreeMap<YearMonth, Double> monthlyTotals = new TreeMap<>();

       for (Payment payment : payments) {
           if (payment.getPaymentDate() == null) {
               continue;
           }

           YearMonth month = YearMonth.from(payment.getPaymentDate());

           monthlyTotals.put(
                   month,
                   monthlyTotals.getOrDefault(month, 0.0)
                           + payment.getAmount()
           );
       }

       if (monthlyTotals.isEmpty()) {
           report.append("No monthly payment data available.\n");
       } else {
           for (Map.Entry<YearMonth, Double> entry
                   : monthlyTotals.entrySet()) {
               report.append(String.format(
                       "%s : KSh %.2f%n",
                       entry.getKey(), entry.getValue()
               ));
           }
       }

       report.append("\nOUTSTANDING BALANCES\n");
       report.append("--------------------------------------------\n");

       boolean outstandingFound = false;

       for (Reservation reservation : reservations) {
           if (reservation.getStatus().equalsIgnoreCase("Cancelled")) {
               continue;
           }

           double cost = calculateReservationCost(reservation);
           double paid = getTotalPaid(reservation.getReservationId());
           double balance = Math.max(0, cost - paid);

           if (balance > 0.009) {
               outstandingFound = true;

               report.append(String.format(
                       "%s | Guest: %s | Outstanding: KSh %.2f%n",
                       reservation.getReservationId(),
                       reservation.getGuestId(),
                       balance
               ));
           }
       }

       if (!outstandingFound) {
           report.append("No outstanding balances.\n");
       }

       report.append("\nRESERVATION PAYMENT STATUS\n");
       report.append("--------------------------------------------\n");

       for (Reservation reservation : reservations) {
           report.append(String.format(
                   "%s | %s | %s%n",
                   reservation.getReservationId(),
                   reservation.getStatus(),
                   getPaymentStatus(reservation.getReservationId())
           ));
       }

       report.append("\n============================================\n");
       report.append(" END OF FINANCIAL REPORT\n");
       report.append("============================================\n");

       return report.toString();
   }

   private static void exportFinancialReports() {
       try {
           Files.createDirectories(Paths.get(REPORT_DIRECTORY));

           String report = buildFinancialReport();

           Files.write(
                   Paths.get(REPORT_FILE),
                   report.getBytes(java.nio.charset.StandardCharsets.UTF_8)
           );

           System.out.println("Financial report exported successfully.");
           System.out.println("File location: " + REPORT_FILE);

       } catch (IOException e) {
           System.out.println("Could not export financial report: "
                   + e.getMessage());
       }
   }

   // ==================== SYSTEM DATA INTEGRITY CHECK ====================

   private static void runDataIntegrityCheck() {
       System.out.println("\n========== SYSTEM DATA INTEGRITY CHECK ==========");
       System.out.println("Checking guest, room, reservation and payment records...\n");

       int errors = 0;
       int warnings = 0;

       Set<String> guestIds = new HashSet<>();
       Set<String> identificationNumbers = new HashSet<>();
       Set<String> guestEmails = new HashSet<>();
       Set<String> guestPhones = new HashSet<>();

       for (Guest guest : guests) {
           if (guest.getGuestId() == null
                   || guest.getGuestId().trim().isEmpty()) {
               System.out.println("ERROR: Guest has a missing ID.");
               errors++;
           } else if (!guestIds.add(guest.getGuestId().toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate guest ID: "
                       + guest.getGuestId());
               errors++;
           }

           if (guest.getFullName() == null
                   || guest.getFullName().trim().isEmpty()) {
               System.out.println("ERROR: Guest has a missing name.");
               errors++;
           }

           if (guest.getIdentificationNumber() == null
                   || guest.getIdentificationNumber().trim().isEmpty()) {
               System.out.println("ERROR: Guest "
                       + guest.getGuestId() + " has no identification number.");
               errors++;
           } else if (!identificationNumbers.add(
                   guest.getIdentificationNumber().toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate guest identification number.");
               errors++;
           }

           if (guest.getEmail() == null || !isValidEmail(guest.getEmail())) {
               System.out.println("ERROR: Invalid email for guest "
                       + guest.getGuestId());
               errors++;
           } else if (!guestEmails.add(
                   guest.getEmail().toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate guest email: "
                       + guest.getEmail());
               errors++;
           }

           if (guest.getPhoneNumber() == null
                   || !isValidPhone(guest.getPhoneNumber())) {
               System.out.println("ERROR: Invalid phone number for guest "
                       + guest.getGuestId());
               errors++;
           } else if (!guestPhones.add(
                   normalizePhone(guest.getPhoneNumber()))) {
               System.out.println("ERROR: Duplicate guest phone number.");
               errors++;
           }
       }

       Set<String> roomIds = new HashSet<>();
       Set<String> roomNumbers = new HashSet<>();

       for (Room room : rooms) {
           if (room.getRoomId() == null || room.getRoomId().trim().isEmpty()) {
               System.out.println("ERROR: Room has a missing ID.");
               errors++;
           } else if (!roomIds.add(room.getRoomId().toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate room ID: "
                       + room.getRoomId());
               errors++;
           }

           if (room.getRoomNumber() == null
                   || room.getRoomNumber().trim().isEmpty()) {
               System.out.println("ERROR: Room "
                       + room.getRoomId() + " has no room number.");
               errors++;
           } else if (!roomNumbers.add(
                   room.getRoomNumber().toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate room number: "
                       + room.getRoomNumber());
               errors++;
           }

           if (room.getRoomType() == null
                   || room.getRoomType().trim().isEmpty()) {
               System.out.println("ERROR: Room "
                       + room.getRoomId() + " has no room type.");
               errors++;
           }

           if (room.getCapacity() <= 0) {
               System.out.println("ERROR: Invalid capacity for room "
                       + room.getRoomId());
               errors++;
           }

           if (!Double.isFinite(room.getPricePerNight())
                   || room.getPricePerNight() <= 0) {
               System.out.println("ERROR: Invalid price for room "
                       + room.getRoomId());
               errors++;
           }

           if (!isValidRoomStatus(room.getStatus())) {
               System.out.println("ERROR: Invalid status for room "
                       + room.getRoomId());
               errors++;
           }
       }

       Set<String> reservationIds = new HashSet<>();

       for (Reservation reservation : reservations) {
           String reservationId = reservation.getReservationId();

           if (reservationId == null || reservationId.trim().isEmpty()) {
               System.out.println("ERROR: Reservation has a missing ID.");
               errors++;
           } else if (!reservationIds.add(
                   reservationId.toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate reservation ID: "
                       + reservationId);
               errors++;
           }

           if (findGuestById(reservation.getGuestId()) == null) {
               System.out.println("ERROR: Reservation "
                       + reservationId + " references a missing guest.");
               errors++;
           }

           Room room = findRoomById(reservation.getRoomId());

           if (room == null) {
               System.out.println("ERROR: Reservation "
                       + reservationId + " references a missing room.");
               errors++;
           }

           if (reservation.getCheckInDate() == null
                   || reservation.getCheckOutDate() == null
                   || !reservation.getCheckOutDate()
                   .isAfter(reservation.getCheckInDate())) {
               System.out.println("ERROR: Invalid dates in reservation "
                       + reservationId);
               errors++;
           }

           if (reservation.getNumberOfGuests() <= 0) {
               System.out.println("ERROR: Invalid guest count in reservation "
                       + reservationId);
               errors++;
           } else if (room != null
                   && reservation.getNumberOfGuests() > room.getCapacity()) {
               System.out.println("ERROR: Reservation "
                       + reservationId + " exceeds room capacity.");
               errors++;
           }

           if (!"Confirmed".equalsIgnoreCase(reservation.getStatus())
                   && !"Cancelled".equalsIgnoreCase(reservation.getStatus())) {
               System.out.println("ERROR: Invalid reservation status for "
                       + reservationId);
               errors++;
           }
       }

       // Check overlapping confirmed reservations.
       for (int i = 0; i < reservations.size(); i++) {
           Reservation first = reservations.get(i);

           if (first.getStatus().equalsIgnoreCase("Cancelled")
                   || first.getCheckInDate() == null
                   || first.getCheckOutDate() == null) {
               continue;
           }

           for (int j = i + 1; j < reservations.size(); j++) {
               Reservation second = reservations.get(j);

               if (second.getStatus().equalsIgnoreCase("Cancelled")
                       || second.getCheckInDate() == null
                       || second.getCheckOutDate() == null) {
                   continue;
               }

               if (first.getRoomId().equalsIgnoreCase(second.getRoomId())
                       && first.getCheckInDate()
                       .isBefore(second.getCheckOutDate())
                       && first.getCheckOutDate()
                       .isAfter(second.getCheckInDate())) {

                   System.out.println("ERROR: Overlapping reservations: "
                           + first.getReservationId() + " and "
                           + second.getReservationId());
                   errors++;
               }
           }
       }

       Set<String> paymentIds = new HashSet<>();
       Map<String, Double> paymentTotals = new HashMap<>();

       for (Payment payment : payments) {
           String paymentId = payment.getPaymentId();

           if (paymentId == null || paymentId.trim().isEmpty()) {
               System.out.println("ERROR: Payment has a missing ID.");
               errors++;
           } else if (!paymentIds.add(
                   paymentId.toLowerCase(Locale.ROOT))) {
               System.out.println("ERROR: Duplicate payment ID: "
                       + paymentId);
               errors++;
           }

           Reservation reservation =
                   findReservationById(payment.getReservationId());

           if (reservation == null) {
               System.out.println("ERROR: Payment "
                       + paymentId + " references a missing reservation.");
               errors++;
           }

           if (payment.getPaymentDate() == null) {
               System.out.println("ERROR: Payment "
                       + paymentId + " has no payment date.");
               errors++;
           } else if (payment.getPaymentDate().isAfter(LocalDate.now())) {
               System.out.println("ERROR: Payment "
                       + paymentId + " has a future payment date.");
               errors++;
           }

           if (!Double.isFinite(payment.getAmount())
                   || payment.getAmount() <= 0) {
               System.out.println("ERROR: Invalid amount for payment "
                       + paymentId);
               errors++;
           }

           boolean validMethod = false;

           for (String method : PAYMENT_METHODS) {
               if (payment.getPaymentMethod() != null
                       && method.equalsIgnoreCase(payment.getPaymentMethod())) {
                   validMethod = true;
                   break;
               }
           }

           if (!validMethod) {
               System.out.println("ERROR: Invalid payment method for "
                       + paymentId);
               errors++;
           }

           if (payment.getReservationId() != null
                   && Double.isFinite(payment.getAmount())) {
               String key = payment.getReservationId().toLowerCase(Locale.ROOT);

               paymentTotals.put(
                       key,
                       paymentTotals.getOrDefault(key, 0.0)
                               + payment.getAmount()
               );
           }
       }

       for (Map.Entry<String, Double> entry : paymentTotals.entrySet()) {
           Reservation reservation = findReservationById(entry.getKey());

           if (reservation == null) {
               continue;
           }

           double cost = calculateReservationCost(reservation);

           if (entry.getValue() > cost + 0.009) {
               System.out.println("ERROR: Payments exceed reservation cost for "
                       + reservation.getReservationId());
               errors++;
           }
       }

       if (errors == 0) {
           System.out.println("No data integrity errors were found.");
       }

       if (warnings > 0) {
           System.out.println("Warnings: " + warnings);
       }

       System.out.println("\n========== INTEGRITY CHECK SUMMARY ==========");
       System.out.println("Guest records checked: " + guests.size());
       System.out.println("Room records checked: " + rooms.size());
       System.out.println("Reservation records checked: " + reservations.size());
       System.out.println("Payment records checked: " + payments.size());
       System.out.println("Errors found: " + errors);
       System.out.println("Warnings found: " + warnings);

       if (errors == 0) {
           System.out.println("Result: DATA INTEGRITY CHECK PASSED");
       } else {
           System.out.println("Result: DATA INTEGRITY ISSUES FOUND");
       }

       System.out.println("No records were automatically changed or deleted.");
   }

   // ==================== FILE STORAGE ====================

   private static void loadGuests() {
       guests = loadData(GUEST_FILE, Guest.class);
   }

   private static void loadRooms() {
       rooms = loadData(ROOM_FILE, Room.class);
   }

   private static void loadReservations() {
       reservations = loadData(RESERVATION_FILE, Reservation.class);
   }

   private static void loadPayments() {
       payments = loadData(PAYMENT_FILE, Payment.class);
   }

   private static <T> ArrayList<T> loadData(String fileName, Class<T> type) {
       ArrayList<T> records = new ArrayList<>();
       Path path = Paths.get(fileName);

       if (!Files.exists(path)) {
           return records;
       }

       try (ObjectInputStream input = new ObjectInputStream(
               Files.newInputStream(path))) {

           Object storedObject = input.readObject();

           if (!(storedObject instanceof ArrayList<?>)) {
               System.out.println("Invalid data format in " + fileName);
               return records;
           }

           ArrayList<?> storedRecords = (ArrayList<?>) storedObject;

           for (Object item : storedRecords) {
               if (type.isInstance(item)) {
                   records.add(type.cast(item));
               } else {
                   System.out.println("Unexpected record type in "
                           + fileName + ". A record was skipped.");
               }
           }

           System.out.println("Loaded " + records.size()
                   + " records from " + fileName);

       } catch (IOException | ClassNotFoundException e) {
           System.out.println("Could not load " + fileName + ": "
                   + e.getMessage());
           System.out.println("The existing file has not been overwritten.");
       }

       return records;
   }

   private static boolean saveGuests() {
       return saveData(GUEST_FILE, guests);
   }

   private static boolean saveRooms() {
       return saveData(ROOM_FILE, rooms);
   }

   private static boolean saveReservations() {
       return saveData(RESERVATION_FILE, reservations);
   }

   private static boolean savePayments() {
       return saveData(PAYMENT_FILE, payments);
   }

   private static boolean saveData(String fileName, ArrayList<?> records) {
       Path target = Paths.get(fileName);
       Path temporary = Paths.get(fileName + ".tmp");

       try {
           Path parent = target.getParent();

           if (parent != null) {
               Files.createDirectories(parent);
           }

           try (ObjectOutputStream output = new ObjectOutputStream(
                   Files.newOutputStream(
                           temporary,
                           StandardOpenOption.CREATE,
                           StandardOpenOption.TRUNCATE_EXISTING,
                           StandardOpenOption.WRITE))) {

               output.writeObject(records);
               output.flush();
           }

           try {
               Files.move(
                       temporary,
                       target,
                       StandardCopyOption.REPLACE_EXISTING,
                       StandardCopyOption.ATOMIC_MOVE
               );

           } catch (AtomicMoveNotSupportedException e) {
               Files.move(
                       temporary,
                       target,
                       StandardCopyOption.REPLACE_EXISTING
               );
           }

           return true;

       } catch (IOException e) {
           System.out.println("File saving error for " + fileName
                   + ": " + e.getMessage());

           try {
               Files.deleteIfExists(temporary);
           } catch (IOException cleanupError) {
               System.out.println("Could not remove temporary file: "
                       + cleanupError.getMessage());
           }

           return false;
       }
   }

   // ==================== ID SEQUENCE RECOVERY ====================

   private static void updateNextGuestNumber() {
       nextGuestNumber = findNextNumber(
               guests.stream().map(Guest::getGuestId).toArray(String[]::new),
               "G"
       );
   }

   private static void updateNextRoomNumber() {
       nextRoomNumber = findNextNumber(
               rooms.stream().map(Room::getRoomId).toArray(String[]::new),
               "R"
       );
   }

   private static void updateNextReservationNumber() {
       nextReservationNumber = findNextNumber(
               reservations.stream()
                       .map(Reservation::getReservationId)
                       .toArray(String[]::new),
               "RES"
       );
   }

   private static void updateNextPaymentNumber() {
       nextPaymentNumber = findNextNumber(
               payments.stream()
                       .map(Payment::getPaymentId)
                       .toArray(String[]::new),
               "PAY"
       );
   }

   private static int findNextNumber(String[] ids, String prefix) {
       int highest = 1000;

       for (String id : ids) {
           if (id == null || !id.toUpperCase(Locale.ROOT).startsWith(prefix)) {
               continue;
           }

           try {
               int number = Integer.parseInt(id.substring(prefix.length()));
               highest = Math.max(highest, number);
           } catch (NumberFormatException e) {
               System.out.println("Warning: Could not read ID sequence from "
                       + id);
           }
       }

       return highest + 1;
   }

   // ==================== INPUT VALIDATION HELPERS ====================

   private static int readInt() {
       while (true) {
           String input = scanner.nextLine().trim();

           try {
               return Integer.parseInt(input);
           } catch (NumberFormatException e) {
               System.out.print("Invalid input. Enter a whole number: ");
           }
       }
   }

   private static double readDouble() {
       while (true) {
           String input = scanner.nextLine().trim();

           try {
               double value = Double.parseDouble(input);

               if (!Double.isFinite(value)) {
                   System.out.print("Enter a finite numeric value: ");
                   continue;
               }

               return value;

           } catch (NumberFormatException e) {
               System.out.print("Invalid input. Enter a numeric value: ");
           }
       }
   }

   private static LocalDate readDate() {
       while (true) {
           String input = scanner.nextLine().trim();

           try {
               return LocalDate.parse(input);

           } catch (DateTimeParseException e) {
               System.out.print(
                       "Invalid date. Use YYYY-MM-DD and try again: "
               );
           }
       }
   }

} // END OF HOTEL RESERVATION MANAGEMENT SYSTEM
