public interface ITransaction {
    void deposit(double amount);
    void withdraw(double amount) throws InsufficientFundsException;
    void logTransaction(String type, double amount);
}
