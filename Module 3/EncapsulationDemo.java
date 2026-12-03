class BankAccount {

    // private: only code inside this class can touch it directly
    private double balance;

    BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            balance = 0;
            System.out.println("Initial balance can't be negative. Starting at 0.");
        }
    }

    // Controlled "read" access
    public double getBalance() {
        return balance;
    }

    // Controlled "write" access with validation
    public void setBalance(double newBalance) {
        if (newBalance < 0) {
            System.out.println("Invalid balance: " + newBalance + ". Balance cannot be negative!");
        } else {
            balance = newBalance;
            System.out.println("Balance updated to " + balance);
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit must be greater than 0.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds. Balance is " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrew " + amount + ". New balance: " + balance);
        }
    }
}

public class EncapsulationDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);
        System.out.println("Starting balance: " + account.getBalance());

        // 1 & 2. Try setting the balance to -1000 and observe what happens
        System.out.println("\n--- Trying to set balance to -1000 ---");
        account.setBalance(-1000);
        System.out.println("Balance after attempt: " + account.getBalance()); // still 5000.0

        // A valid update goes through the same method
        System.out.println("\n--- Setting a valid balance ---");
        account.setBalance(7000);

        // 3. Try accessing account.balance directly.
        // Remove the // from the next two lines, then compile, to see the error:
        //
        // account.balance = -1000;
        // System.out.println(account.balance);
        //
        // javac says: error: balance has private access in BankAccount

        // The allowed way: public methods
        System.out.println("\n--- Using public methods ---");
        account.deposit(500);
        account.withdraw(200);
        System.out.println("Final balance: " + account.getBalance());
    }
}