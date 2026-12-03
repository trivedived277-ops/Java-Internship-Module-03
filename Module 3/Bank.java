
import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;

    public Bank() {
        accounts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    // Create account
    public void createAccount(String name, int accountNumber,
                              double initialBalance) {

        if (initialBalance < 0) {
            System.out.println("Invalid initial balance!");
            return;
        }

        if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exists!");
            return;
        }

        Account account = new Account(name, accountNumber, initialBalance);
        accounts.add(account);

        System.out.println("Account created successfully!");
    }

    // Find account
    private Account findAccount(int accountNumber) {

        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    // Deposit
    public void deposit(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null || amount <= 0) {
            System.out.println("Invalid account or amount!");
            return;
        }

        account.deposit(amount);

        transactions.add(new Transaction(
            "Deposit", amount,
            "Money deposited into account " + accountNumber,
            accountNumber
        ));

        System.out.println("Deposit successful!");
    }

    // Withdraw
    public void withdraw(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null || amount <= 0) {
            System.out.println("Invalid account or amount!");
            return;
        }

        if (account.withdraw(amount)) {

            transactions.add(new Transaction(
                "Withdrawal", amount,
                "Money withdrawn from account " + accountNumber,
                accountNumber
            ));

            System.out.println("Withdrawal successful!");

        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Check balance
    public void checkBalance(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: Rs. " + account.getBalance());
    }

    // Account-specific transaction history
    public void showTransactions(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        boolean found = false;

        for (Transaction transaction : transactions) {

            if (transaction.getAccountNumber() == accountNumber) {
                transaction.displayTransaction();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found for this account!");
        }
    }
}
