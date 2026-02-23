import java.util.Scanner;
import java.util.Random;

// Represents a bank account tied to a user
class BankAccount {
    private String accountId;
    private String ownerName;
    private double balance;

    public BankAccount(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
        // generate a simple unique-ish ID
        this.accountId = "ACC" + (1000 + new Random().nextInt(8999));
    }

    public String getAccountId() { return accountId; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    // deposit money into account, returns false if amount is invalid
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    // withdraw money, returns false if insufficient funds or bad input
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }
}

// ATM class that handles user interaction and operations
class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // check and print current balance
    public void checkBalance() {
        System.out.println("\nAccount: " + account.getAccountId());
        System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
    }

    // handle deposit flow
    public void deposit() {
        System.out.print("\nEnter amount to deposit: Rs. ");
        double amount = readAmount();
        if (amount < 0) return; // readAmount already printed error

        if (account.deposit(amount)) {
            System.out.printf("Deposit successful. New balance: Rs. %.2f%n", account.getBalance());
        } else {
            System.out.println("Invalid amount. Deposit cancelled.");
        }
    }

    // handle withdrawal flow
    public void withdraw() {
        System.out.print("\nEnter amount to withdraw: Rs. ");
        double amount = readAmount();
        if (amount < 0) return;

        if (amount > account.getBalance()) {
            System.out.printf("Insufficient balance. Available: Rs. %.2f%n", account.getBalance());
        } else if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful. Remaining balance: Rs. %.2f%n", account.getBalance());
        } else {
            System.out.println("Invalid amount. Withdrawal cancelled.");
        }
    }

    // reads a double from input, returns -1 on bad input
    private double readAmount() {
        try {
            double val = Double.parseDouble(scanner.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a numeric value.");
            return -1;
        }
    }

    // main menu loop
    public void start() {
        System.out.println("Welcome, " + account.getOwnerName() + "!");
        System.out.println("Account ID: " + account.getAccountId());

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    checkBalance();
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    System.out.println("Thank you for using the ATM. Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }
        }

        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n---- ATM Menu ----");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }
}

public class task_3 {
    public static void main(String[] args) {
        // create a sample account with starting balance
        BankAccount account = new BankAccount("Rahul Sharma", 5000.00);
        ATM atm = new ATM(account);
        atm.start();
    }
}
