Vehicle Management System

A Java console-based system that manages different types of vehicles using OOP, interfaces, and input validation utilities.
Supported vehicle types:

Car

Motorcycle

Truck

The system allows users to:

Add different types of vehicles

Display all vehicles

Validate all user inputs for safe operation

📁 Project Structure

Each class is stored in its own .java file:

Main.java
Vehicle.java
CarVehicle.java
MotorVehicle.java
TruckVehicle.java
Car.java
Motorcycle.java
Truck.java
VehicleUtilities.java

📘 Documentation
Overview of Classes and Interfaces

1. Vehicle Interface

Represents common properties shared by all vehicles.

Methods:

String getMake()

String getModel()

int getYearOfManufacture()

2. CarVehicle Interface

Adds properties specific to cars:

void setNumberOfDoors(int numberOfDoors)

int getNumberOfDoors()

void setFuelType(String fuelType)

String getFuelType()

3. Car Class

Implements Vehicle and CarVehicle.

Attributes:

make

model

yearOfManufacture

numberOfDoors

fuelType

Includes:

Constructor

Full getter/setter implementation for interfaces

4. MotorVehicle Interface

Motorcycle-specific functionalities:

int getNumberOfWheels()

void setNumberOfWheels(int numberOfWheels)

String getMotorcycleType()

void setMotorcycleType(String motorcycleType)

5. Motorcycle Class

Implements Vehicle and MotorVehicle.

Attributes:

make

model

yearOfManufacture

numberOfWheels

motorcycleType

6. TruckVehicle Interface

Defines truck-specific requirements:

double getCargoCapacity()

void setCargoCapacity(double cargoCapacity)

String getTransmissionType()

void setTransmissionType(String transmissionType)

7. Truck Class

Implements Vehicle and TruckVehicle.

Attributes:

make

model

yearOfManufacture

cargoCapacity

transmissionType

Utility Class: VehicleUtilities

Handles all user input and validation logic, such as:

getUserManufactureYear(Scanner scanner)
➝ Ensures year > 1886 and not in the future

getUserVehicleDetails(Scanner scanner, String vehicleType)

getUserFuelType(Scanner scanner)

getUserMotorcycleType(Scanner scanner)

getUserTransmissionType(Scanner scanner)

getUserCargoCapacity(Scanner scanner)

This design prevents the Main class from becoming too long and centralizes all validation.

Main Class (Main.java)

The system entry point.

Responsibilities:

Display menu

Read user input

Add vehicles

Display vehicles

Exit system

Key Methods:

main(String[] args)

displayMenu()

addCar(...)

addMotorcycle(...)

addTruck(...)

displayAllVehicles(...)

🚗 System Functionalities
✔ Adding Vehicles

Users can add:

Car → doors, fuel type

Motorcycle → wheels, motorcycle type

Truck → cargo capacity, transmission

✔ Display Vehicles

The system shows all stored vehicles with full details.

✔ Input Validation

System validates:

Year of manufacture

Fuel type

Motorcycle type

Transmission type

Capacity (non-negative)

Menu selection

Numerical inputs

✔ Exception Handling

Prevents crashes from:

Non-numeric input

Invalid year

Invalid vehicle configuration

🧪 Testing Results
✔ Valid Entry Examples

1. Car

(Screenshot section in your project)

2. Motorcycle

(Screenshot section)

3. Truck

(Screenshot section)

4. No data entry

System responds with “No vehicles available.”

5. Display after valid entries

Shows properly formatted details.

❌ Invalid Entry Summary
Case Requirement Invalid Example
Menu 1–5 only letters, symbols, decimals
Manufacture Year 1886–current year 1500, 3000
Car Doors positive integer 0, negative
Fuel Type 1–3 7, words
Motorcycle Wheels must be valid number decimals, words
Motorcycle Type 1–3 9, abc
Cargo Capacity ≥ 0 negative value
Transmission 1–2 words, decimals
Menu Errors

Valid: 1–5

Invalid: letters, decimals, out-of-range numbers

Car Errors

Invalid Year

Invalid Fuel Type

Motorcycle Errors

Invalid Year

Invalid Type

Truck Errors

Invalid Year

Invalid Cargo Capacity

Invalid Transmission Type

📌 Summary

This Vehicle Management System:

Uses OOP, interfaces, abstraction, input validation, and clean separation of concerns

Maintains a modular structure for easier maintenance

Prevents all common invalid input errors

Offers a clear user-friendly menu interface

This makes the system reliable and easy to extend—for example, adding SUVs, buses, or EV-specific classes in the future.
