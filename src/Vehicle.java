/**
 * Abstract superclass of every vehicle in the system.
 *
 * It stores the data that all vehicles share and declares the engine methods
 * that each concrete subclass must implement in its own way.
 */
public abstract class Vehicle {

    /** Year of the first production car; earlier years are rejected. */
    private static final int MIN_YEAR = 1886;

    // protected: subclasses can read these fields directly.
    // final: no subclass can replace the validated values.
    protected final String brand;
    protected final int year;

    /**
     * Initializes the data common to all vehicles.
     * Subclasses call this constructor through super(brand, year).
     *
     * @param brand manufacturer name
     * @param year  production year
     * @throws IllegalArgumentException if brand is blank or year is before 1886
     */
    protected Vehicle(String brand, int year) {
        if (year < MIN_YEAR) {
            throw new IllegalArgumentException("Year must be " + MIN_YEAR + " or later, but was " + year);
        }
        this.brand = requireText(brand, "Brand");
        this.year = year;
    }

    // ---------- Abstract methods (implemented by each subclass) ----------

    /** Starts the engine in the way specific to the vehicle type. */
    public abstract void startEngine();

    /** Stops the engine in the way specific to the vehicle type. */
    public abstract void stopEngine();

    // ---------- Concrete methods (inherited by all subclasses) ----------

    /** Prints the vehicle brand and year. */
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    /**
     * Checks that a text value is not null or blank and returns it trimmed.
     * Default (package-private) access: a helper for classes of this package only.
     */
    static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value.trim();
    }
}
