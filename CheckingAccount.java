public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName, double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException("Overdraft limit exceeded. Max available (including overdraft): $" + (balance + overdraftLimit));
        }
        balance -= amount;
        logTransaction("WITHDRAWAL", amount);
    }

    @Override
    public String getAccountType() {
        return "CHECKING";
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + overdraftLimit;
    }
}
