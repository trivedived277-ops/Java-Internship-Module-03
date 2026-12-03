import java.util.ArrayList;
import java.util.Scanner;

class Account {

    private final int accountNumber;
    private final String holderName;
    private double balance;
    private final ArrayList<String> transactions = new ArrayList<>();

    Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        transactions.add("Account opened");
    }

    int getAccountNumber() {
        return accountNumber;
    }

    String getHolderName() {
        return holderName;
    }

    double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        balance += amount;
        transactions.add(String.format("Deposited Rs. %.2f | Balance: Rs. %.2f", amount, balance));
    }

    // Returns false if there isn't enough money
    boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(String.format("Withdrew  Rs. %.2f | Balance: Rs. %.2f", amount, balance));
        return true;
    }

    void showHistory() {
        System.out.println("Transaction history for account " + accountNumber + " (" + holderName + "):");
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + transactions.get(i));
        }
    }
}

public class BankingSystem {

    private static final ArrayList<Account> accounts = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);
    private static int nextAccountNumber = 1001;

    public static void main(String[] args) {

        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    showHistory();
                    break;
                case 6:
                    displayAllAccounts();
                    break;
                case 7:
                    System.out.println("Thank you for using the Banking System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 7.");
            }
        } while (choice != 7);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== BANK MENU =====");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. Transaction History");
        System.out.println("6. Display All Accounts");
        System.out.println("7. Exit");
    }

    private static void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        Account account = new Account(nextAccountNumber++, name);
        accounts.add(account);
        System.out.println("Account created! Account number: " + account.getAccountNumber());
    }

    private static void deposit() {
        Account account = askForAccount();
        if (account == null) {
            return;
        }
        double amount = readAmount("Enter amount to deposit: ");
        account.deposit(amount);
        System.out.printf("Deposited Rs. %.2f. New balance: Rs. %.2f%n", amount, account.getBalance());
    }

    private static void withdraw() {
        Account account = askForAccount();
        if (account == null) {
            return;
        }
        double amount = readAmount("Enter amount to withdraw: ");
        if (account.withdraw(amount)) {
            System.out.printf("Withdrew Rs. %.2f. New balance: Rs. %.2f%n", amount, account.getBalance());
        } else {
            System.out.printf("Insufficient funds. Balance is Rs. %.2f%n", account.getBalance());
        }
    }

    private static void checkBalance() {
        Account account = askForAccount();
        if (account != null) {
            System.out.printf("Balance for %s: Rs. %.2f%n", account.getHolderName(), account.getBalance());
        }
    }

    private static void showHistory() {
        Account account = askForAccount();
        if (account != null) {
            account.showHistory();
        }
    }

    private static void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts have been created yet.");
            return;
        }
        System.out.println("\n===== All Accounts =====");
        System.out.printf("%-8s %-20s %s%n", "Acc No", "Holder", "Balance");
        for (Account a : accounts) {
            System.out.printf("%-8d %-20s Rs. %.2f%n", a.getAccountNumber(), a.getHolderName(), a.getBalance());
        }
    }

    // Asks for an account number and returns the matching account, or null
    private static Account askForAccount() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts exist yet. Create one first (option 1).");
            return null;
        }
        int number = readInt("Enter account number: ");
        for (Account a : accounts) {
            if (a.getAccountNumber() == number) {
                return a;
            }
        }
        System.out.println("Account not found.");
        return null;
    }

    // Keeps asking until the user enters a whole number
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    // Keeps asking until the user enters a positive amount
    private static double readAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0) {
                    return amount;
                }
                System.out.println("Amount must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}