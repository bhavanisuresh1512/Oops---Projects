import java.util.Scanner;

class Account {

    protected String accountHolder;
    protected double balance;

    public Account(String accountHolder, double balance) {
        this.accountHolder = accountHolder; 
        this.balance = balance;
    }

    public void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    public void calculateInterest() {
        System.out.println("Interest not defined.");
    }
}

class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance);
        this.interestRate = interestRate;   
    }

    @Override
    public void calculateInterest() {
        double interest = balance * interestRate / 100;  
        System.out.println("Savings Account Interest: " + interest);
    }
}

class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(String accountHolder, double balance, double overdraftLimit) {
        super(accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void calculateInterest() {
        System.out.println("Current Account does not provide interest.");
    }

    public void showOverdraft() {
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}

public class BankSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();

        Account[] accounts = new Account[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Choose Account Type:");
            System.out.println("1. Savings Account");
            System.out.println("2. Current Account");

            int choice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Balance: ");
            double balance = sc.nextDouble();

            if (choice == 1) {
                System.out.print("Enter Interest Rate: ");
                double rate = sc.nextDouble();
                accounts[i] = new SavingsAccount(name, balance, rate); 
            } else {
                System.out.print("Enter Overdraft Limit: ");
                double limit = sc.nextDouble();
                accounts[i] = new CurrentAccount(name, balance, limit); 
            }
        }

        System.out.println("\n===== Account Details =====");

        for (int i = 0; i < n; i++) {
            System.out.println("\nPerson " + (i + 1));
            accounts[i].displayDetails();
            accounts[i].calculateInterest();
        }

        sc.close();
    }
}