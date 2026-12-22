/**
 * A cargo truck. Direct subclass of Vehicle.
 */
public class Truck extends Vehicle {

    private final double capacity; // maximum load in tons
    private final int numAxles;

    /**
     * @param brand    manufacturer name
     * @param year     production year
     * @param capacity maximum load in tons (must be positive)
     * @param numAxles number of axles (at least 2)
     * @throws IllegalArgumentException if any value is invalid
     */
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        // Written as !(capacity > 0) so that NaN is rejected too
        if (!(capacity > 0) || Double.isInfinite(capacity)) {
            throw new IllegalArgumentException("Capacity must be a positive number, but was " + capacity);
        }
        if (numAxles < 2) {
            throw new IllegalArgumentException("A truck needs at least 2 axles, but was " + numAxles);
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck " + brand + ": diesel engine started after preheating.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck " + brand + ": air brakes set, diesel engine stopped.");
    }

    /** Prints the common vehicle information and then the truck details. */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, Axles: " + numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
