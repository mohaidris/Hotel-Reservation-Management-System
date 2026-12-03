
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
        System.out.println("Updated guest information:");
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

        System.out.println("\nGuest details selected for deletion:");
        guest.displayGuest();

        System.out.print("Are you sure you want to delete this guest? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {

            guests.remove(guest);

            saveGuests();

            System.out.println("\nGuest deleted successfully!");

        } else if (confirmation.equalsIgnoreCase("N")) {

            System.out.println("\nGuest deletion cancelled.");

        } else {

            System.out.println("\nInvalid confirmation. Guest was not deleted.");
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
