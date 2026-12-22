/**
 * Driver program for the Vehicle Management System.
 *
 * Creates vehicles and drivers, assigns the drivers, stores the vehicles in an
 * array and processes them through the common Vehicle type.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Create vehicles
        Car car = new Car("Toyota Camry", 2021, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Ural Gear Up", 2019, true);
        Truck truck = new Truck("Volvo FH16", 2020, 25.0, 3);
        ElectricCar electricCar = new ElectricCar("Tesla Model 3", 2023, 4, 75);

        // 2. Create drivers
        Driver aruzhan = new Driver("Aruzhan Bekova", "KZ-104582");
        Driver timur = new Driver("Timur Akhmetov", "KZ-207316");

        // A vehicle without a driver is handled safely (no NullPointerException)
        printHeader("Before assigning drivers");
        System.out.print(car.getBrand() + " -> ");
        car.displayDriver();
        System.out.println();

        // 3. Assign drivers; each driver is shared by two vehicles (aggregation)
        car.assignDriver(aruzhan);
        electricCar.assignDriver(aruzhan);
        motorcycle.assignDriver(timur);
        truck.assignDriver(timur);

        // 4. Store all vehicles in one array of the superclass type
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        // 5. The overridden version of each method is chosen at run time
        printHeader("Processing the vehicle array");
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        // 6. Display the driver of each vehicle
        printHeader("Driver of each vehicle");
        for (Vehicle vehicle : vehicles) {
            System.out.print(vehicle.getBrand() + " -> ");
            vehicle.displayDriver();
        }
    }

    /** Prints a section title. */
    private static void printHeader(String title) {
        System.out.println("==================================================");
        System.out.println(" " + title);
        System.out.println("==================================================");
    }
}
