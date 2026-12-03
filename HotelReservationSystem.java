import java.util.Scanner;

public class HotelReservationSystem {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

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

            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Guest Management selected.");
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
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}