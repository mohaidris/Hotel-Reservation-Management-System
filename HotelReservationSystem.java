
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
        System.out.println("-----------------------------------");
        System.out.println("Guest ID: " + guestId);
        System.out.println("Full Name: " + fullName);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("National ID/Passport: " + identificationNumber);
        System.out.println("-----------------------------------");
    }
}

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Guest> guests = new ArrayList<>();

    private static final String DATA_DIRECTORY = "data";
    private static final String GUEST_FILE = DATA_DIRECTORY + "/guests.dat";

    private static int nextGuestNumber = 1001;

    public static void main(String[] args) {

        loadGuests();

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
                    System.out.println("Room Management will be implemented in a future commit.");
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
                    System.out.println("Thank you for using the Hotel Reservation Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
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
            System.out.println("3. Search Guest");
            System.out.println("4. Return to Main Menu");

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
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);
    }

    private static void registerGuest() {

        System.out.println("\n========== GUEST REGISTRATION ==========");

        String fullName;

        while (true) {
            System.out.print("Enter full name: ");
            fullName = scanner.nextLine().trim();

            if (!fullName.isEmpty() && fullName.matches("[\\p{L} .'-]+")) {
                break;
            }

            System.out.println("Invalid name. Please enter a valid full name.");
        }

        String phoneNumber;

        while (true) {
            System.out.print("Enter phone number: ");
            phoneNumber = scanner.nextLine().trim();

            if (phoneNumber.matches("\\+?[0-9]{7,15}")) {
                break;
            }

            System.out.println("Invalid phone number. Enter 7-15 digits, optionally starting with +.");
        }

        String email;

        while (true) {
            System.out.print("Enter email address: ");
            email = scanner.nextLine().trim();

            if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                break;
            }

            System.out.println("Invalid email address. Please try again.");
        }

        String identificationNumber;

        while (true) {
            System.out.print("Enter National ID/Passport number: ");
            identificationNumber = scanner.nextLine().trim();

            if (identificationNumber.isEmpty()) {
                System.out.println("Identification number cannot be empty.");
                continue;
            }

            if (identificationExists(identificationNumber)) {
                System.out.println("A guest with this identification number already exists.");
                continue;
            }

            break;
        }

        String guestId = "G" + nextGuestNumber++;

        Guest guest = new Guest(
                guestId,
                fullName,
                phoneNumber,
                email,
                identificationNumber
        );

        guests.add(guest);

        saveGuests();

        System.out.println("\nGuest registered successfully!");
        System.out.println("Assigned Guest ID: " + guestId);
    }

    private static boolean identificationExists(String identificationNumber) {

        for (Guest guest : guests) {
            if (guest.getIdentificationNumber().equalsIgnoreCase(identificationNumber)) {
                return true;
            }
        }

        return false;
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
        System.out.println("You can search using:");
        System.out.println("- Guest ID");
        System.out.println("- Full Name");
        System.out.println("- Phone Number");
        System.out.println("- National ID/Passport Number");

        System.out.print("\nEnter your search term: ");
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
            System.out.println("\nNo matching guest found.");
        } else {
            System.out.println("\nSearch results:");

            for (Guest guest : matchingGuests) {
                guest.displayGuest();
            }

            System.out.println("Matching guests found: " + matchingGuests.size());
        }
    }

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

    private static int readInteger(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
