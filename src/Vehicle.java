public abstract class Vehicle {
    // Subclasses can use brand; year stays private to Vehicle.
    protected String brand;
    private int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.driver = null;
    }

    // Aggregation: an existing Driver can be shared by several vehicles.
    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    // Composition-style ownership: the vehicle creates its own Driver.
    public void assignDriver(String name, String licenseNumber) {
        this.driver = new Driver(name, licenseNumber);
    }

    // Default (package-private) access: Main is in the same package.
    void displayDriverInfo() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned.");
        }
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}
