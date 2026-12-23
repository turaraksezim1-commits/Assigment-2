/**
 * Abstract base class for all vehicles in the Vehicle Management System.
 */
public abstract class Vehicle {
    private final String brand;
    private final int year;
    private Driver driver;

    protected Vehicle(String brand, int year, Driver driver) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Year must be positive.");
        }
        this.brand = brand;
        this.year = year;
        this.driver = driver;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    protected String getBrand() {
        return brand;
    }

    protected int getYear() {
        return year;
    }
}
