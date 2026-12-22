/**
 * A motorcycle, with or without a sidecar. Direct subclass of Vehicle.
 */
public class Motorcycle extends Vehicle {

    private final boolean hasSidecar;

    /**
     * @param brand      manufacturer name
     * @param year       production year
     * @param hasSidecar true if a sidecar is attached
     * @throws IllegalArgumentException if brand or year is invalid
     */
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + brand + ": engine started with the kick starter.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + ": engine stopped with the kill switch.");
    }

    /** Prints the common vehicle information and then the motorcycle details. */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }

    // Named after the field; "isHasSidecar" would read badly.
    public boolean hasSidecar() {
        return hasSidecar;
    }
}
