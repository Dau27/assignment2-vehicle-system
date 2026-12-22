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

    // private: a vehicle has a driver, reachable only through the methods below.
    // It stays null until a driver is assigned.
    private Driver driver;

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

    /**
     * Assigns a driver to this vehicle, replacing the previous one.
     * The same driver may be assigned to several vehicles.
     *
     * @param driver the driver to assign
     * @throws IllegalArgumentException if driver is null
     */
    public void assignDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Cannot assign a null driver");
        }
        this.driver = driver;
    }

    /** Prints the assigned driver, or a message if there is no driver yet. */
    public void displayDriver() {
        if (driver == null) {
            System.out.println("Driver: not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    /** @return the assigned driver, or null if there is no driver yet */
    public Driver getDriver() {
        return driver;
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
