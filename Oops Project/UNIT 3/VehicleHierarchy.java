import java.util.Scanner;

class Vehicle {

    protected String brand;
    protected int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;   // ✅ fixed
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }

    public void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {

    private int doors;

    public Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }

    @Override
    public void start() {
        System.out.println("Car starts with a key.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + doors);
    }
}

class Bike extends Vehicle {

    private boolean hasGear;

    public Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    @Override
    public void start() {
        System.out.println("Bike starts with self/kick start.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has Gear: " + hasGear);
    }
}

public class VehicleHierarchy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Type (car/bike): ");
        String type = sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Speed: ");
        int speed = sc.nextInt();

        Vehicle v;

        if (type.equalsIgnoreCase("car")) {
            System.out.print("Enter Number of Doors: ");
            int doors = sc.nextInt();
            v = new Car(brand, speed, doors);
        } else {
            System.out.print("Has Gear? (true/false): ");
            boolean gear = sc.nextBoolean();
            v = new Bike(brand, speed, gear);
        }

        System.out.println("\n--- Vehicle Details ---");
        v.displayInfo();
        v.start();

        sc.close();
    }
}