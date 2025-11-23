import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class VehicleUtilities {

    public static int getUserManufactureYear(Scanner scanner) {
        int currentYear = LocalDate.now().getYear();
        int year = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter year of manufacture: ");
                year = scanner.nextInt();

                if (year > 1886 && year <= currentYear) {
                    valid = true;
                } else {
                    System.out.println("Year must be greater than 1886 and not in the future. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid year.");
                scanner.next(); // Clear the invalid input
                System.out.println("Please try again.");
            }
        }

        return year;
    }

    public static String[] getUserVehicleDetails(Scanner scanner, String vehicleType) {
        String[] details = new String[2];
        System.out.print("Enter make of the " + vehicleType + ": ");
        details[0] = scanner.nextLine();
        System.out.print("Enter model of the " + vehicleType + ": ");
        details[1] = scanner.nextLine();
        return details;
    }

    public static String getUserFuelType(Scanner scanner) {
        String fuelType = "";
        while (fuelType.isEmpty()) {
            try {
                System.out.print("Enter fuel type number (1. Petrol / 2. Diesel / 3. Electric): ");
                switch (scanner.nextInt()) {
                    case 1 -> fuelType = "Petrol";
                    case 2 -> fuelType = "Diesel";
                    case 3 -> fuelType = "Electric";
                    default -> System.out.println("Invalid fuel type choice. Please enter a valid number.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                scanner.next(); // Clear the invalid input
                System.out.println("Please try again.");
            }
            System.out.println();
        }
        return fuelType;
    }

    public static String getUserMotorcycleType(Scanner scanner) {
        String motorcycleType = "";
        while (motorcycleType.isEmpty()) {
            try {
                System.out.print("Enter motorcycle type number(1. Sport / 2. Cruiser / 3. Off-road): ");
                switch (scanner.nextInt()) {
                    case 1 -> motorcycleType = "Sport";
                    case 2 -> motorcycleType = "Cruiser";
                    case 3 -> motorcycleType = "Off-road";
                    default -> System.out.println("Invalid motorcycle type choice. Please enter a valid number.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                scanner.next(); // Clear the invalid input
            }
            System.out.println();
        }
        return motorcycleType;
    }

    public static String getUserTransmissionType(Scanner scanner) {
        String transmissionType = "";
        while (transmissionType.isEmpty()) {
            try {
                System.out.print("Enter transmission type number(1. Manual / 2. Automatic): ");
                switch (scanner.nextInt()) {
                    case 1 -> transmissionType = "Manual";
                    case 2 -> transmissionType = "Automatic";
                    default -> System.out.println("Invalid transmission type choice. Please enter a valid number.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1 or 2).");
                scanner.next(); // Clear the invalid input
                System.out.println("Please try again.");
            }
            System.out.println();
        }
        return transmissionType;
    }

    public static double getUserCargoCapacity(Scanner scanner) {
        double cargoCapacity = -1;
        while (cargoCapacity < 0) {
            try {
                System.out.print("Enter cargo capacity in tons: ");
                cargoCapacity = scanner.nextDouble();
                if (cargoCapacity < 0) {
                    System.out.println("Cargo capacity must be non-negative. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid cargo capacity.");
                scanner.next(); // Clear the invalid input
                System.out.println("Please try again.");
            }
        }
        return cargoCapacity;
    }
}
