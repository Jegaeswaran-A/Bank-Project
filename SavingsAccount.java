public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String ownerName, double initialBalance, double interestRate) {
        super(accountNumber, ownerName, initialBalance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        deposit(interest);
        // Overwrite the normal deposit log with an interest log to be clearer
        transactionHistory.remove(transactionHistory.size() - 1);
        logTransaction("INTEREST_APPLIED", interest);
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }
    
    @Override
    public String toCSV() {
        return super.toCSV() + "," + interestRate;
    }
}
