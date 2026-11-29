import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankAccountDAO {

    // 1. Insert account
    public void insertAccount(BankAccount account) {

        String query = "INSERT INTO bank_accounts "
                + "(accountId, customerName, accountType, balance) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account created successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    // 2. Search account by ID
    public BankAccount searchAccount(int accountId) {

        String query = "SELECT * FROM bank_accounts "
                + "WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String type = rs.getString("accountType");

                    int id = rs.getInt("accountId");
                    String name = rs.getString("customerName");
                    double balance = rs.getDouble("balance");

                    if (type.equalsIgnoreCase("Savings")) {
                        return new SavingsAccount(id, name, balance);
                    } else {
                        return new CurrentAccount(id, name, balance);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }

        return null;
    }

    // 3. Update balance in database
    private boolean updateBalance(int accountId, double balance) {

        String query = "UPDATE bank_accounts SET balance = ? "
                + "WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, balance);
            ps.setInt(2, accountId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }

        return false;
    }

    // 4. Deposit money
    public void deposit(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Enter a valid deposit amount.");
            return;
        }

        BankAccount account = searchAccount(accountId);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double newBalance = account.getBalance() + amount;

        if (updateBalance(accountId, newBalance)) {
            System.out.println("Deposit successful!");
            System.out.println("New Balance: " + newBalance);
        }
    }

    // 5. Withdraw money
    public void withdraw(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
            return;
        }

        BankAccount account = searchAccount(accountId);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        if (amount > account.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        double newBalance = account.getBalance() - amount;

        if (updateBalance(accountId, newBalance)) {
            System.out.println("Withdrawal successful!");
            System.out.println("New Balance: " + newBalance);
        }
    }

    // 6. Display account information
    public void displayAccount(BankAccount account) {

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("\n--- Account Information ---");

        System.out.println("Account ID: "
                + account.getAccountId());

        System.out.println("Customer Name: "
                + account.getCustomerName());

        System.out.println("Account Type: "
                + account.getAccountType());

        System.out.println("Balance: "
                + account.getBalance());

        System.out.println("Interest: "
                + account.calculateInterest());
    }
}