import java.util.*;

class MobileRecharge {

    private String mobileNumber;
    private String planType;
    private double amount;

    MobileRecharge(String mobileNumber) {
        this.mobileNumber = mobileNumber;
        this.planType = "Basic Plan";
        this.amount = 99;
    }

    MobileRecharge(String mobileNumber, boolean unlimited) {
        this.mobileNumber = mobileNumber;
        this.planType = "Unlimited Plan";
        this.amount = 199;
    }

    MobileRecharge(String mobileNumber, int dataGB) {
        this.mobileNumber = mobileNumber;
        this.planType = dataGB + "GB Data Plan";
        this.amount = dataGB * 25;
    }

    void display() {
        System.out.println("\nRecharge Details:");
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("Plan Type     : " + planType);
        System.out.println("Amount        : ₹" + amount);
    }
}

public class MobileRechargeApp {   // 👈 changed class name

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MobileRecharge recharge;

        System.out.println("1. Basic Recharge");
        System.out.println("2. Unlimited Recharge");
        System.out.println("3. Data Recharge");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter mobile number: ");
        String number = sc.nextLine();

        if (choice == 1) {
            recharge = new MobileRecharge(number);
        } 
        else if (choice == 2) {
            recharge = new MobileRecharge(number, true);
        } 
        else if (choice == 3) {
            System.out.print("Enter data in GB: ");
            int data = sc.nextInt();
            recharge = new MobileRecharge(number, data);
        } 
        else {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        recharge.display();
        sc.close();
    }
}