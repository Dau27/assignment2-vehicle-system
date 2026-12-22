/**
 * A passenger car. Direct subclass of Vehicle.
 */
public class Car extends Vehicle {

    private final int doors;
    private final String fuelType;

    /**
     * @param brand    manufacturer name
     * @param year     production year
     * @param doors    number of doors (must be positive)
     * @param fuelType type of fuel, for example "Petrol"
     * @throws IllegalArgumentException if any value is invalid
     */
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0) {
            throw new IllegalArgumentException("Number of doors must be positive, but was " + doors);
        }
        this.doors = doors;
        this.fuelType = requireText(fuelType, "Fuel type");
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + ": engine started with the ignition key.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": engine stopped.");
    }

    /** Prints the common vehicle information and then the car details. */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel type: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
