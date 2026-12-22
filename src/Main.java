public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("MAN", 2020, 12.5, 3);

        // The same Driver object is assigned to the car and truck.
        Driver sharedDriver = new Driver("Alex", "DL1001");
        car.assignDriver(sharedDriver);
        truck.assignDriver(sharedDriver);

        // The motorcycle creates and stores its own Driver object.
        motorcycle.assignDriver("Sam", "DL1002");

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();
            System.out.println("------------------------------");
        }
    }
}
