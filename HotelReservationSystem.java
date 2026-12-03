
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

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

    public void displayGuest() {

        System.out.println("------------------------------------");
        System.out.println("Guest ID: " + guestId);
        System.out.println("Full Name: " + fullName);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Identification Number: " + identificationNumber);
    }
}

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);

    private static final String DATA_DIRECTORY = "data";
    private static final String GUEST_FILE = DATA_DIRECTORY + "/guests.dat";

    private static ArrayList<Guest> guests = new ArrayList<>();

    private static int guestCounter = 1001;

    public static void main(String[] args) {

        loadGuests();

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Guest Management");
            System.out.println("2. Room Management");
            System.out.println("3. Reservation Management");
            System.out.println("4. Payment Management");
            System.out.println("5. Reports");
            System.out.println("6. Exit");
            System.out.println("====================================");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    guestManagement();
                    break;

                case 2:
                    System.out.println("Room Management selected.");
                    break;

                case 3:
                    System.out.println("Reservation Management selected.");
                    break;

                case 4:
                    System.out.println("Payment Management selected.");
                    break;

                case 5:
                    System.out.println("Reports selected.");
                    break;

                case 6:
                    saveGuests();
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }

    private static void guestManagement() {

        int choice;

        do {
            System.out.println("\n========== GUEST MANAGEMENT ==========");
            System.out.println("1. Register Guest");
            System.out.println("2. View All Guests");
            System.out.println("3. Return to Main Menu");
            System.out.println("======================================");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    registerGuest();
                    break;

                case 2:
                    viewAllGuests();
                    break;

                case 3:
                    System.out.println("Returning to main menu.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    private static void registerGuest() {

        System.out.println("\n========== GUEST REGISTRATION ==========");

        String fullName;

        while (true) {
            System.out.print("Enter full name: ");
            fullName = scanner.nextLine().trim();

            if (fullName.matches("[\\p{L}][\\p{L} .'-]*")
                    && fullName.contains(" ")) {
                break;
            }

            System.out.println("Enter a valid full name.");
        }

        String phoneNumber;

        while (true) {
            System.out.print("Enter phone number: ");
            phoneNumber = scanner.nextLine().trim();

            if (phoneNumber.matches("\\+?[0-9]{10,15}")) {
                break;
            }

            System.out.println("Invalid phone number.");
        }

        String email;

        while (true) {
            System.out.print("Enter email address: ");
            email = scanner.nextLine().trim();

            if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                break;
            }

            System.out.println("Invalid email address.");
        }

        String identificationNumber;

        while (true) {
            System.out.print("Enter National ID or Passport Number: ");
            identificationNumber = scanner.nextLine().trim();

            if (identificationNumber.matches("[A-Za-z0-9-]{5,20}")) {
                break;
            }

            System.out.println("Invalid identification number.");
        }

        for (Guest guest : guests) {

            if (guest.getIdentificationNumber()
                    .equalsIgnoreCase(identificationNumber)) {

                System.out.println("A guest with this identification number already exists.");
                return;
            }
        }

        String guestId = "G" + guestCounter++;

        Guest newGuest = new Guest(
                guestId,
                fullName,
                phoneNumber,
                email,
                identificationNumber
        );

        guests.add(newGuest);

        saveGuests();

        System.out.println("\nGuest registered successfully!");
        System.out.println("Generated Guest ID: " + guestId);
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

        System.out.println("------------------------------------");
        System.out.println("Total Registered Guests: " + guests.size());
    }

    private static void saveGuests() {

        try {

            File directory = new File(DATA_DIRECTORY);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            try (ObjectOutputStream output =
                         new ObjectOutputStream(new FileOutputStream(GUEST_FILE))) {

                output.writeObject(guests);
            }

            System.out.println("Guest records saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving guest records: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadGuests() {

        File file = new File(GUEST_FILE);

        if (!file.exists()) {
            System.out.println("No previous guest records found. Starting fresh.");
            return;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {

            Object savedData = input.readObject();

            if (!(savedData instanceof ArrayList<?>)) {
                throw new IOException("Invalid guest data format.");
            }

            ArrayList<?> loadedData = (ArrayList<?>) savedData;

            for (Object item : loadedData) {
                if (!(item instanceof Guest)) {
                    throw new IOException("Invalid guest record found.");
                }
            }

            guests = (ArrayList<Guest>) loadedData;

            guestCounter = 1001;

            for (Guest guest : guests) {

                try {
                    int idNumber = Integer.parseInt(
                            guest.getGuestId().substring(1)
                    );

                    guestCounter = Math.max(guestCounter, idNumber + 1);

                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    System.out.println("Warning: An invalid guest ID was found.");
                }
            }

            System.out.println("Guest records loaded successfully.");
            System.out.println("Total guests loaded: " + guests.size());

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading guest records: " + e.getMessage());
        }
    }

    private static int readInteger(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
