/**
 * Abstract superclass representing a general vehicle.
 * Demonstrates abstraction, encapsulation, and composition with a Driver.
 */
public abstract class Vehicle {
    // Protected fields allow direct access from subclasses and same-package classes
    protected String brand;
    protected int year;

    // Default (package-private) field representing composition (each Vehicle has a Driver)
    Driver driver;

    /**
     * Constructor to initialize brand and year.
     *
     * @param brand the manufacturer/brand of the vehicle
     * @param year  the manufacturing year
     */
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Abstract methods to be implemented by subclasses
    public abstract void startEngine();
    public abstract void stopEngine();

    /**
     * Concrete method to display basic vehicle information.
     */
    public void displayInfo() {
        System.out.println("Vehicle Info -> Brand: " + brand + ", Year: " + year);
    }

    // Setter and getter for Driver with null-safety handling
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayDriverDetails() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver Info  -> No driver assigned to this vehicle.");
        }
    }
}
