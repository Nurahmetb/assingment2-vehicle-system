import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleTest {
    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream stream = new PrintStream(bytes)) {
            System.setOut(stream);
            action.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString();
    }

    private static void check(String actual, String... expected) {
        for (String value : expected) {
            if (!actual.contains(value)) {
                throw new AssertionError("Missing output: " + value);
            }
        }
    }

    private static String vehicleOutput(Vehicle vehicle) {
        return capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, true);
        Truck truck = new Truck("MAN", 2020, 12.5, 3);

        check(vehicleOutput(car), "Toyota car engine started.", "Brand: Toyota",
                "Year: 2022", "Doors: 4", "Fuel type: Petrol",
                "Toyota car engine stopped.");
        check(vehicleOutput(motorcycle), "Honda motorcycle engine started.",
                "Brand: Honda", "Year: 2021", "Has sidecar: true",
                "Honda motorcycle engine stopped.");
        check(vehicleOutput(truck), "MAN truck engine started.", "Brand: MAN",
                "Year: 2020", "Capacity: 12.5 tonnes", "Number of axles: 3",
                "MAN truck engine stopped.");

        check(capture(car::displayDriverInfo), "No driver assigned.");
        Driver shared = new Driver("Alex", "DL1001");
        car.assignDriver(shared);
        truck.assignDriver(shared);
        check(capture(car::displayDriverInfo), "Driver: Alex", "License number: DL1001");
        check(capture(truck::displayDriverInfo), "Driver: Alex", "License number: DL1001");

        motorcycle.assignDriver("Sam", "DL1002");
        check(capture(motorcycle::displayDriverInfo), "Driver: Sam", "License number: DL1002");
        car.assignDriver(null);
        check(capture(car::displayDriverInfo), "No driver assigned.");
        check(capture(truck::displayDriverInfo), "Driver: Alex");

        // Main exercises the heterogeneous array and dynamic dispatch.
        String mainOutput = capture(() -> Main.main(new String[0]));
        check(mainOutput, "Toyota car engine started.", "Honda motorcycle engine started.",
                "MAN truck engine started.", "Toyota car engine stopped.",
                "Honda motorcycle engine stopped.", "MAN truck engine stopped.",
                "Driver: Alex", "Driver: Sam");
        if (mainOutput.split("------------------------------", -1).length != 4) {
            throw new AssertionError("Expected exactly three processed vehicles");
        }

        System.out.println("All tests passed.");
    }
}
