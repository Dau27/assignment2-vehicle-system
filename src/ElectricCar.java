/**
 * An electric car: a direct subclass of Car and an indirect subclass of Vehicle.
 * Demonstrates multi-level inheritance (ElectricCar -> Car -> Vehicle).
 */
public class ElectricCar extends Car {

    private final int batteryCapacity; // in kWh

    /**
     * Calls the Car constructor, which in turn calls the Vehicle constructor.
     *
     * @param brand           manufacturer name
     * @param year            production year
     * @param doors           number of doors (must be positive)
     * @param batteryCapacity battery capacity in kWh (must be positive)
     * @throws IllegalArgumentException if any value is invalid
     */
    public ElectricCar(String brand, int year, int doors, int batteryCapacity) {
        super(brand, year, doors, "Electric");
        if (batteryCapacity <= 0) {
            throw new IllegalArgumentException("Battery capacity must be positive, but was " + batteryCapacity);
        }
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Electric car " + brand + ": electric motor switched on silently.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Electric car " + brand + ": electric motor switched off.");
    }

    /** Prints the car information and then the battery capacity. */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }
}
