import java.util.List;

public class BankManager {
    private List<Account> accounts;

    public BankManager() {
        // Load data from file at startup
        this.accounts = FileManager.loadAccounts();
    }

    public void addAccount(Account newAccount) {
        // Check if account number already exists
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(newAccount.getAccountNumber())) {
                System.out.println("Error: Account number " + newAccount.getAccountNumber() + " already exists.");
                return;
            }
        }
        accounts.add(newAccount);
        saveChanges();
        System.out.println("Account created successfully!");
    }

    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null; // Not found
    }

    public void viewAllAccounts() {
        System.out.println("\n--- All Bank Accounts ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts registered in the database.");
            return;
        }
        for (Account acc : accounts) {
            System.out.println(acc.toString());
        }
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
            System.out.println("Deposit successful. New balance: $" + String.format("%.2f", acc.getBalance()));
            saveChanges();
        } else {
            System.out.println("Error: Account not found.");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            try {
                acc.withdraw(amount);
                System.out.println("Withdrawal successful. New balance: $" + String.format("%.2f", acc.getBalance()));
                saveChanges();
            } catch (InsufficientFundsException e) {
                System.out.println("Transaction Failed: " + e.getMessage());
            }
        } else {
            System.out.println("Error: Account not found.");
        }
    }

    public void transfer(String fromAccNum, String toAccNum, double amount) {
        Account fromAcc = findAccount(fromAccNum);
        Account toAcc = findAccount(toAccNum);

        if (fromAcc == null || toAcc == null) {
            System.out.println("Error: One or both accounts not found.");
            return;
        }

        try {
            fromAcc.withdraw(amount); // Overdraft or InsufficientFundsException handled
            toAcc.deposit(amount);
            System.out.println("Transfer of $" + amount + " successful!");
            saveChanges();
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer Failed: " + e.getMessage() + " in the sender's account.");
        }
    }
    
    public void printTransactionHistory(String accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            System.out.println("\n--- Transaction History for " + accountNumber + " ---");
            List<String> history = acc.getTransactionHistory();
            if (history.isEmpty()) {
                System.out.println("No transactions yet.");
            } else {
                for (String log : history) {
                    System.out.println(log);
                }
            }
        } else {
             System.out.println("Error: Account not found.");
        }
    }

    // Save current state to text file
    private void saveChanges() {
        FileManager.saveAccounts(accounts);
    }
}
