import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static BankManager bankManager = new BankManager();

    public static void main(String[] args) {
        boolean exit = false;
        System.out.println("==========================================");
        System.out.println("   Welcome to the Bank Management System  ");
        System.out.println("     (Data is auto-saved to text file)    ");
        System.out.println("==========================================");

        while (!exit) {
            printMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    bankManager.viewAllAccounts();
                    break;
                case 3:
                    performDeposit();
                    break;
                case 4:
                    performWithdrawal();
                    break;
                case 5:
                    performTransfer();
                    break;
                case 6:
                    viewHistory();
                    break;
                case 7:
                    exit = true;
                    System.out.println("Thank you for using the Bank System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1-7.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create New Account");
        System.out.println("2. View All Accounts");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Transfer Funds");
        System.out.println("6. View Transaction History");
        System.out.println("7. Exit");
        System.out.print("Your choice: ");
    }

    private static void createAccount() {
        System.out.println("\n--- Create Account ---");
        System.out.println("1. Savings Account");
        System.out.println("2. Checking Account");
        System.out.print("Select account type (1 or 2): ");
        int type = getIntInput();
        
        if (type != 1 && type != 2) {
             System.out.println("Invalid account type.");
             return;
        }

        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        
        System.out.print("Enter Owner Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Deposit: $");
        double initial = getDoubleInput();

        if (type == 1) {
            System.out.print("Enter Interest Rate (e.g., 2.5 for 2.5%): ");
            double rate = getDoubleInput();
            bankManager.addAccount(new SavingsAccount(accNum, name, initial, rate));
        } else {
            System.out.print("Enter Overdraft Limit: $");
            double limit = getDoubleInput();
            bankManager.addAccount(new CheckingAccount(accNum, name, initial, limit));
        }
    }

    private static void performDeposit() {
        System.out.print("\nEnter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter Deposit Amount: $");
        double amount = getDoubleInput();
        bankManager.deposit(accNum, amount);
    }

    private static void performWithdrawal() {
        System.out.print("\nEnter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter Withdrawal Amount: $");
        double amount = getDoubleInput();
        bankManager.withdraw(accNum, amount);
    }

    private static void performTransfer() {
        System.out.print("\nEnter Sender Account Number: ");
        String fromAcc = scanner.nextLine();
        System.out.print("Enter Receiver Account Number: ");
        String toAcc = scanner.nextLine();
        System.out.print("Enter Transfer Amount: $");
        double amount = getDoubleInput();
        bankManager.transfer(fromAcc, toAcc, amount);
    }
    
    private static void viewHistory() {
        System.out.print("\nEnter Account Number to View History: ");
        String accNum = scanner.nextLine();
        bankManager.printTransactionHistory(accNum);
    }

    // Helper methods for safe input
    private static int getIntInput() {
        int val = -1;
        try {
            val = scanner.nextInt();
        } catch (InputMismatchException e) {
            // will return -1
        } finally {
            scanner.nextLine(); // clear buffer
        }
        return val;
    }

    private static double getDoubleInput() {
        double val = -1.0;
        try {
            val = scanner.nextDouble();
        } catch (InputMismatchException e) {
            // will return -1.0
        } finally {
            scanner.nextLine(); // clear buffer
        }
        return val;
    }
}
