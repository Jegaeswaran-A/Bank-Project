import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String FILE_PATH = "accounts.txt";

    public static void saveAccounts(List<Account> accounts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Account acc : accounts) {
                writer.write(acc.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file: " + e.getMessage());
        }
    }

    public static List<Account> loadAccounts() {
        List<Account> loadedAccounts = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return loadedAccounts; // Return empty if no file yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 4) {
                    String type = data[0];
                    String accNum = data[1];
                    String owner = data[2];
                    double balance = Double.parseDouble(data[3]);

                    if (type.equals("SAVINGS") && data.length == 5) {
                        double rate = Double.parseDouble(data[4]);
                        loadedAccounts.add(new SavingsAccount(accNum, owner, balance, rate));
                    } else if (type.equals("CHECKING") && data.length == 5) {
                        double limit = Double.parseDouble(data[4]);
                        loadedAccounts.add(new CheckingAccount(accNum, owner, balance, limit));
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data from file. Starting with empty database.");
        }
        return loadedAccounts;
    }
}
