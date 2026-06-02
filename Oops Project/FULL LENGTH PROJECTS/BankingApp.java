import java.util.*;

class Account {

    protected int accNo;
    protected String name;
    protected double balance;

    public Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited!");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void display() {
        System.out.println(accNo + " | " + name + " | Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance - 500) {
            balance -= amount;
            System.out.println("Withdrawn from Savings Account");
        } else {
            System.out.println("Minimum balance required!");
        }
    }
}

class CurrentAccount extends Account {

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrawn from Current Account");
    }
}

class Bank {

    private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
        System.out.println("Account Created Successfully!");
    }

    public void showAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (Account acc : accounts) {
            acc.display();
        }
    }

    public Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.accNo == accNo)
                return acc;
        }
        return null;
    }
}

public class BankingApp {  

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n===== Banking System =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Show Accounts");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {

                System.out.print("Enter Account No: ");
                int accNo = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Balance: ");
                double bal = Double.parseDouble(sc.nextLine());

                bank.addAccount(new SavingsAccount(accNo, name, bal));

            } 
            else if (choice == 2) {

                System.out.print("Enter Account No: ");
                int accNo = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Balance: ");
                double bal = Double.parseDouble(sc.nextLine());

                bank.addAccount(new CurrentAccount(accNo, name, bal));

            } 
            else if (choice == 3) {

                System.out.print("Enter Account No: ");
                int accNo = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Amount: ");
                double amt = Double.parseDouble(sc.nextLine());

                Account acc = bank.findAccount(accNo);

                if (acc != null)
                    acc.deposit(amt);
                else
                    System.out.println("Account not found!");
            } 
            else if (choice == 4) {

                System.out.print("Enter Account No: ");
                int accNo = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Amount: ");
                double amt = Double.parseDouble(sc.nextLine());

                Account acc = bank.findAccount(accNo);

                if (acc != null)
                    acc.withdraw(amt);
                else
                    System.out.println("Account not found!");
            } 
            else if (choice == 5) {

                bank.showAccounts();

            } 
            else if (choice == 6) {

                System.out.println("Exiting...");
                break;

            } 
            else {

                System.out.println("Invalid choice!");
            }
        }

        sc.close();   
    }
}
