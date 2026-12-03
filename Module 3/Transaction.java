
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private String description;
    private String dateTime;
    private int accountNumber;

    public Transaction(String type, double amount,
                       String description, int accountNumber) {

        this.type = type;
        this.amount = amount;
        this.description = description;
        this.accountNumber = accountNumber;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void displayTransaction() {

        System.out.println("Type: " + type);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Description: " + description);
        System.out.println("Date: " + dateTime);
        System.out.println("-------------------------");
    }
}

