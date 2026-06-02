import java.util.Scanner;

abstract class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Current Balance: " + (int) balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Withdrawn Amount: " + (int) amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankApp { 

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of accounts: ");
        int n = sc.nextInt();

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nAccount " + (i + 1));

            System.out.print("Enter initial balance: ");
            double balance = sc.nextDouble();

            accounts[i] = new SavingsAccount(balance);

            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();

            accounts[i].withdraw(amount);
            accounts[i].displayBalance();
        }

        sc.close();
    }
}