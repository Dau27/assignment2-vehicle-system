import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Simple tests for the Vehicle Management System (no external libraries needed).
 * Exits with code 1 if any check fails.
 */
public class VehicleSystemTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testCar();
        testMotorcycle();
        testTruck();
        testElectricCar();
        testDriverRelationships();
        testVehicleArray();
        testInvalidData();

        System.out.println();
        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    // ---------- Each subclass independently ----------

    private static void testCar() {
        Car car = new Car("Toyota", 2021, 4, "Petrol");
        check("Car: super constructor sets brand and year",
                car.getBrand().equals("Toyota") && car.getYear() == 2021);
        check("Car: own fields are set", car.getDoors() == 4 && car.getFuelType().equals("Petrol"));
        checkOutput("Car: startEngine", car::startEngine,
                "Car Toyota: engine started with the ignition key.");
        checkOutput("Car: stopEngine", car::stopEngine, "Car Toyota: engine stopped.");
        checkOutput("Car: displayInfo", car::displayInfo,
                "Brand: Toyota, Year: 2021", "Doors: 4, Fuel type: Petrol");
    }

    private static void testMotorcycle() {
        Motorcycle moto = new Motorcycle("Ural", 2019, true);
        check("Motorcycle: super constructor sets brand and year",
                moto.getBrand().equals("Ural") && moto.getYear() == 2019);
        check("Motorcycle: own field is set",
                moto.hasSidecar() && !new Motorcycle("Honda", 2020, false).hasSidecar());
        checkOutput("Motorcycle: startEngine", moto::startEngine,
                "Motorcycle Ural: engine started with the kick starter.");
        checkOutput("Motorcycle: stopEngine", moto::stopEngine,
                "Motorcycle Ural: engine stopped with the kill switch.");
        checkOutput("Motorcycle: displayInfo", moto::displayInfo,
                "Brand: Ural, Year: 2019", "Sidecar: Yes");
    }

    private static void testTruck() {
        Truck truck = new Truck("Volvo", 2020, 25.0, 3);
        check("Truck: super constructor sets brand and year",
                truck.getBrand().equals("Volvo") && truck.getYear() == 2020);
        check("Truck: own fields are set", truck.getCapacity() == 25.0 && truck.getNumAxles() == 3);
        checkOutput("Truck: startEngine", truck::startEngine,
                "Truck Volvo: diesel engine started after preheating.");
        checkOutput("Truck: stopEngine", truck::stopEngine,
                "Truck Volvo: air brakes set, diesel engine stopped.");
        checkOutput("Truck: displayInfo", truck::displayInfo,
                "Brand: Volvo, Year: 2020", "Capacity: 25.0 t, Axles: 3");
    }

    private static void testElectricCar() {
        ElectricCar electric = new ElectricCar("Tesla", 2023, 4, 75);
        check("ElectricCar: constructor chain sets inherited fields",
                electric.getBrand().equals("Tesla") && electric.getYear() == 2023
                        && electric.getDoors() == 4 && electric.getFuelType().equals("Electric"));
        check("ElectricCar: own field is set", electric.getBatteryCapacity() == 75);
        checkOutput("ElectricCar: startEngine", electric::startEngine,
                "Electric car Tesla: electric motor switched on silently.");
        checkOutput("ElectricCar: stopEngine", electric::stopEngine,
                "Electric car Tesla: electric motor switched off.");
        checkOutput("ElectricCar: displayInfo", electric::displayInfo,
                "Brand: Tesla, Year: 2023", "Doors: 4, Fuel type: Electric", "Battery: 75 kWh");
    }

    // ---------- Driver-Vehicle relationships ----------

    private static void testDriverRelationships() {
        Driver first = new Driver("Aruzhan", "KZ-1");
        Driver second = new Driver("Timur", "KZ-2");
        Vehicle car = new Car("Toyota", 2021, 4, "Petrol");
        Vehicle truck = new Truck("Volvo", 2020, 25.0, 3);

        checkOutput("Driver: displayDriverInfo", first::displayDriverInfo,
                "Driver: Aruzhan, License: KZ-1");
        check("Vehicle has no driver at first", car.getDriver() == null);
        checkOutput("Missing driver is displayed safely", car::displayDriver, "Driver: not assigned");

        car.assignDriver(first);
        truck.assignDriver(first);
        check("One driver is shared by two vehicles",
                car.getDriver() == first && truck.getDriver() == first);
        checkOutput("Assigned driver is displayed", car::displayDriver, "Driver: Aruzhan, License: KZ-1");

        car.assignDriver(second);
        check("Changing one vehicle's driver does not affect the other",
                car.getDriver() == second && truck.getDriver() == first);

        checkRejected("Null driver is rejected", () -> car.assignDriver(null));
        check("Driver is unchanged after a rejected assignment", car.getDriver() == second);
    }

    // ---------- Array processing ----------

    private static void testVehicleArray() {
        Vehicle[] vehicles = {
            new Car("A", 2001, 4, "Petrol"),
            new Motorcycle("B", 2002, false),
            new Truck("C", 2003, 10.5, 2),
            new ElectricCar("D", 2004, 2, 60)
        };
        check("Array keeps the real type of each vehicle",
                vehicles[0].getClass() == Car.class
                        && vehicles[1].getClass() == Motorcycle.class
                        && vehicles[2].getClass() == Truck.class
                        && vehicles[3].getClass() == ElectricCar.class);

        checkOutput("Loop calls the overridden methods", () -> {
            for (Vehicle vehicle : vehicles) {
                vehicle.startEngine();
                vehicle.displayInfo();
                vehicle.stopEngine();
            }
        },
                "Car A: engine started with the ignition key.",
                "Brand: A, Year: 2001", "Doors: 4, Fuel type: Petrol",
                "Car A: engine stopped.",
                "Motorcycle B: engine started with the kick starter.",
                "Brand: B, Year: 2002", "Sidecar: No",
                "Motorcycle B: engine stopped with the kill switch.",
                "Truck C: diesel engine started after preheating.",
                "Brand: C, Year: 2003", "Capacity: 10.5 t, Axles: 2",
                "Truck C: air brakes set, diesel engine stopped.",
                "Electric car D: electric motor switched on silently.",
                "Brand: D, Year: 2004", "Doors: 2, Fuel type: Electric", "Battery: 60 kWh",
                "Electric car D: electric motor switched off.");
    }

    // ---------- Invalid data ----------

    private static void testInvalidData() {
        checkRejected("Null brand is rejected", () -> new Motorcycle(null, 2020, false));
        checkRejected("Blank brand is rejected", () -> new Motorcycle("  ", 2020, false));
        checkRejected("Year before 1886 is rejected", () -> new Motorcycle("Honda", 1885, false));
        checkRejected("Zero doors are rejected", () -> new Car("Toyota", 2021, 0, "Petrol"));
        checkRejected("Null fuel type is rejected", () -> new Car("Toyota", 2021, 4, null));
        checkRejected("Zero capacity is rejected", () -> new Truck("Volvo", 2020, 0, 3));
        checkRejected("NaN capacity is rejected", () -> new Truck("Volvo", 2020, Double.NaN, 3));
        checkRejected("One axle is rejected", () -> new Truck("Volvo", 2020, 25.0, 1));
        checkRejected("Zero battery capacity is rejected", () -> new ElectricCar("Tesla", 2023, 4, 0));
        checkRejected("Null driver name is rejected", () -> new Driver(null, "KZ-1"));
        checkRejected("Blank license number is rejected", () -> new Driver("Aruzhan", ""));
    }

    // ---------- Helpers ----------

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((condition ? "[PASS] " : "[FAIL] ") + name);
    }

    /** Runs the action and compares everything it prints with the expected lines. */
    private static void checkOutput(String name, Runnable action, String... expectedLines) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        String newLine = System.lineSeparator();
        check(name, buffer.toString().equals(String.join(newLine, expectedLines) + newLine));
    }

    /** Checks that the action throws IllegalArgumentException. */
    private static void checkRejected(String name, Runnable action) {
        boolean rejected = false;
        try {
            action.run();
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check(name, rejected);
    }
}
