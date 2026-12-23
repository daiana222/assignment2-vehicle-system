// Main program to test all classes
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 15.0, 4);

        Driver driver1 = new Driver("Alex", "DL-12345");
        Driver driver2 = new Driver("Sara", "DL-67890");

        // Assign drivers (driver1 has two vehicles)
        car.setDriver(driver1);
        truck.setDriver(driver1);
        moto.setDriver(driver2);

        Vehicle[] vehicles = { car, moto, truck };

        for (Vehicle v : vehicles) {
            if (v != null) {
                v.startEngine();
                v.displayInfo();
                v.displayDriverDetails();
                v.stopEngine();
                System.out.println("------------------");
            }
        }
    }
}
