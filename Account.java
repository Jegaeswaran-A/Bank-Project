import java.util.ArrayList;
import java.util.List;

public abstract class Account implements ITransaction {
    protected String accountNumber;
    protected String ownerName;
    protected double balance;
    protected List<String> transactionHistory;

    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        if (initialBalance > 0) {
            logTransaction("INITIAL_DEPOSIT", initialBalance);
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public List<String> getTransactionHistory() { return transactionHistory; }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            logTransaction("DEPOSIT", amount);
        }
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds. Current balance: $" + balance);
        }
        balance -= amount;
        logTransaction("WITHDRAWAL", amount);
    }

    @Override
    public void logTransaction(String type, double amount) {
        transactionHistory.add(type + ": $" + amount + " | Balance after: $" + balance);
    }

    // Force subclasses to provide specific account types
    public abstract String getAccountType();

    // Serialize account for file saving
    public String toCSV() {
        return getAccountType() + "," + accountNumber + "," + ownerName + "," + balance;
    }

    @Override
    public String toString() {
        return "Account: " + accountNumber + " | Owner: " + ownerName + " | Type: " + getAccountType() + " | Balance: $" + String.format("%.2f", balance);
    }
}
