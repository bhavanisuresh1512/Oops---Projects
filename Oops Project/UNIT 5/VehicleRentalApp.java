import java.util.Scanner;

abstract class Vehicle {

    protected String name;
    protected double factor;

    public Vehicle(String name, double factor) {
        this.name = name;
        this.factor = factor;
    }

    public String getName() {
        return name;
    }

    public double getFactor() {
        return factor;
    }

    public abstract double calculateRent(int days);
}

class Car extends Vehicle {

    public Car() {
        super("Car", 1.2);
    }

    @Override
    public double calculateRent(int days) {
        return days * 1000 * factor;
    }
}

class Bike extends Vehicle {

    public Bike() {
        super("Bike", 1.0);
    }

    @Override
    public double calculateRent(int days) {
        return days * 1000 * factor;
    }
}

class Scooter extends Vehicle {

    public Scooter() {
        super("Scooter", 0.8);
    }

    @Override
    public double calculateRent(int days) {
        return days * 1000 * factor;
    }
}

class RentalTask extends Thread {

    private Vehicle vehicle;
    private int days;

    public RentalTask(Vehicle vehicle, int days) {
        this.vehicle = vehicle;
        this.days = days;
    }

    @Override
    public void run() {
        double rent = vehicle.calculateRent(days);

        System.out.println("\nVehicle: " + vehicle.getName());
        System.out.println("Days: " + days);
        System.out.println("Factor: " + vehicle.getFactor());
        System.out.println("Total Rent: " + rent);
    }
}

public class VehicleRentalApp {   // 👈 matches file name

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Vehicle Rental System (Factor Based)");
        System.out.println("1. Car (Factor 1.2)");
        System.out.println("2. Bike (Factor 1.0)");
        System.out.println("3. Scooter (Factor 0.8)");

        System.out.print("Choose a vehicle (1-3): ");
        int choice = sc.nextInt();

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        Vehicle vehicle;

        switch (choice) {
            case 1:
                vehicle = new Car();
                break;
            case 2:
                vehicle = new Bike();
                break;
            case 3:
                vehicle = new Scooter();
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        RentalTask task = new RentalTask(vehicle, days);
        task.start();

        try {
            task.join();   // wait for thread
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}