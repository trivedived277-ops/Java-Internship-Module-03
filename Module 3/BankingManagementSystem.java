
import java.util.Scanner;

public class BankingManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
           System.out.println("6. Display All Accounts");
System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter account number: ");
                    int accountNumber = sc.nextInt();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    bank.createAccount(name, accountNumber, balance);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();

                    bank.deposit(accountNumber, deposit);
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawal = sc.nextDouble();

                    bank.withdraw(accountNumber, withdrawal);
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    accountNumber = sc.nextInt();

                    bank.checkBalance(accountNumber);
                    break;

                case 5:
                    bank.showTransactions();
                    break;

                case 6:
    bank.displayAllAccounts();
    break;

case 7:
    System.out.println("Thank you for using our banking system!");
    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);
        sc.close();
    }
}
