/**
 * A person who can drive vehicles.
 *
 * A Driver exists independently of any Vehicle, so the same Driver object can be
 * assigned to several vehicles (aggregation).
 */
public class Driver {

    private final String name;
    private final String licenseNumber;

    /**
     * @param name          full name of the driver
     * @param licenseNumber driving license number
     * @throws IllegalArgumentException if any argument is null or blank
     */
    public Driver(String name, String licenseNumber) {
        this.name = Vehicle.requireText(name, "Driver name");
        this.licenseNumber = Vehicle.requireText(licenseNumber, "License number");
    }

    /** Prints the driver's name and license number. */
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", License: " + licenseNumber);
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
