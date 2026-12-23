/**
 * Demonstrates inheritance, abstraction, method overriding and
 * Vehicle-Driver associations using a polymorphic Vehicle array.
 */
public class Main {
    public static void main(String[] args) {
        // Driver objects are created independently and then assigned to vehicles.
        Driver driverA = new Driver("Alex Morgan", "KZ-123456");
        Driver driverB = new Driver("Sam Taylor", "KZ-654321");

        Vehicle[] vehicles = {
            new Car("Toyota", 2022, 4, "Hybrid", driverA),
            new Motorcycle("Honda", 2021, false, driverA),
            new Truck("Volvo", 2020, 18.5, 3, driverB)
        };

        System.out.println("=== VEHICLE MANAGEMENT SYSTEM ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println();
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            System.out.println("Assigned driver:");
            Driver driver = vehicle.getDriver();
            if (driver != null) {
                driver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
        }

        System.out.println();
        System.out.println("=== ASSOCIATION CHECK ===");
        System.out.println("The same Driver object (Alex Morgan) is assigned "
                + "to both the car and motorcycle.");
    }
}
