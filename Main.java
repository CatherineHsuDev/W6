import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> vehicles = new ArrayList<>();

        boolean running = true;
        while (running) {
            displayMenu();

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1 -> addCar(scanner, vehicles);
                    case 2 -> addMotorcycle(scanner, vehicles);
                    case 3 -> addTruck(scanner, vehicles);
                    case 4 -> displayAllVehicles(vehicles);
                    case 5 -> {
                        running = false;
                        System.out.println("Exiting Vehicle Management System. Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Please choose between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input");
                System.out.println("Please try between 1 and 5.");
                scanner.nextLine(); // Consume invalid input
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                scanner.nextLine(); // Consume invalid input
            }
        }
        scanner.close();
    }

    public static void displayMenu() {
        System.out.println("\nVehicle Management System");
        System.out.println("1. Add Car");
        System.out.println("2. Add Motorcycle");
        System.out.println("3. Add Truck");
        System.out.println("4. Display All Vehicles");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    public static void displayAllVehicles(List<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles available.");
        } else {
            for (Vehicle vehicle : vehicles) {
                System.out.println("-----------------------------------------------------");
                if (vehicle instanceof Car car) {
                    System.out.printf(
                        "Car -%nMake: %s%nModel: %s%nYear: %d%nDoors: %d%nFuel Type: %s%n",
                        car.getMake(),
                        car.getModel(),
                        car.getYearOfManufacture(),
                        car.getNumberOfDoors(),
                        car.getFuelType()
                    );

                } else if (vehicle instanceof Motorcycle motorcycle) {
                    System.out.printf(
                        "Motorcycle -%nMake: %s%nModel: %s%nYear: %d%nWheels: %d%nType: %s%n",
                        motorcycle.getMake(),
                        motorcycle.getModel(),
                        motorcycle.getYearOfManufacture(),
                        motorcycle.getNumberOfWheels(),
                        motorcycle.getMotorcycleType()
                    );
                } else if (vehicle instanceof Truck truck) {
                    System.out.printf(
                        "Truck -%nMake: %s%nModel: %s%nYear: %d%nCargo Capacity: %.2f tons%nTransmission: %s%n",
                        truck.getMake(),
                        truck.getModel(),
                        truck.getYearOfManufacture(),
                        truck.getCargoCapacity(),
                        truck.getTransmissionType()
                    );
                }
            }
        }
    }

    public static void addCar(Scanner scanner, List<Vehicle> vehicles) {
        String[] carDetails = VehicleUtilities.getUserVehicleDetails(scanner, "car");
        String carMake = carDetails[0];
        String carModel = carDetails[1];
        int carYear = VehicleUtilities.getUserManufactureYear(scanner);

        System.out.print("Enter number of doors: ");
        int numberOfDoors = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String fuelType = VehicleUtilities.getUserFuelType(scanner);
        vehicles.add(new Car(carMake, carModel, carYear, numberOfDoors, fuelType));
        System.out.println("Car added successfully.");
    }

    public static void addMotorcycle(Scanner scanner, List<Vehicle> vehicles) {
        String[] motorcycleDetails = VehicleUtilities.getUserVehicleDetails(scanner, "motorcycle");
        String motorcycleMake = motorcycleDetails[0];
        String motorcycleModel = motorcycleDetails[1];
        int motorcycleYear = VehicleUtilities.getUserManufactureYear(scanner);

        System.out.print("Enter number of wheels: ");
        int numberOfWheels = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String motorcycleType = VehicleUtilities.getUserMotorcycleType(scanner);
        vehicles.add(new Motorcycle(motorcycleMake, motorcycleModel, motorcycleYear, numberOfWheels, motorcycleType));
        System.out.println("Motorcycle added successfully.");
    }

    public static void addTruck(Scanner scanner, List<Vehicle> vehicles) {
        String[] truckDetails = VehicleUtilities.getUserVehicleDetails(scanner, "truck");
        String truckMake = truckDetails[0];
        String truckModel = truckDetails[1];
        int truckYear = VehicleUtilities.getUserManufactureYear(scanner);

        double cargoCapacity = VehicleUtilities.getUserCargoCapacity(scanner);
        scanner.nextLine(); // Consume newline

        String transmissionType = VehicleUtilities.getUserTransmissionType(scanner);
        vehicles.add(new Truck(truckMake, truckModel, truckYear, cargoCapacity, transmissionType));
        System.out.println("Truck added successfully.");
    }
}
