
import java.sql.*;
import java.util.Map;
import java.util.TreeMap;

public class CustomerDAO {

    private Connection con;

    private TreeMap<Integer, Customer> customerMap =
            new TreeMap<>();

    public CustomerDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/customer_directory_db",
                "root",
                "admin@123"
        );

        System.out.println("Database connected successfully!");
    }

    // 1. Retrieve customers from MySQL and store in TreeMap
    public void loadCustomers() throws SQLException {
        customerMap.clear();

        String sql = "SELECT * FROM customers";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("customer_id");
            String name = rs.getString("customer_name");
            String phone = rs.getString("phone_number");
            String city = rs.getString("city");

            Customer customer =
                    new Customer(id, name, phone, city);

            customerMap.put(id, customer);
        }

        rs.close();
        st.close();
    }

    // 2. Display all customers using entrySet()
    public void displayAllCustomers() {
        System.out.println("\nCustomer Contact Directory");

        for (Map.Entry<Integer, Customer> entry
                : customerMap.entrySet()) {

            System.out.println("Key: " + entry.getKey());

            entry.getValue().displayDetails();
        }
    }

    // 3. Search customer using customer ID
    public void searchCustomer(int customerId) {
        Customer customer = customerMap.get(customerId);

        if (customer != null) {
            System.out.println("\nCustomer Found:");
            customer.displayDetails();
        } else {
            System.out.println("Customer not found.");
        }
    }

    // 4. Display first customer using firstKey()
    public void displayFirstCustomer() {
        if (!customerMap.isEmpty()) {
            int firstId = customerMap.firstKey();

            System.out.println("\nFirst Customer ID: " + firstId);
            customerMap.get(firstId).displayDetails();
        }
    }

    // 5. Display last customer using lastKey()
    public void displayLastCustomer() {
        if (!customerMap.isEmpty()) {
            int lastId = customerMap.lastKey();

            System.out.println("\nLast Customer ID: " + lastId);
            customerMap.get(lastId).displayDetails();
        }
    }

    // 6. Update phone number in MySQL and TreeMap
    public void updatePhoneNumber(int customerId,
                                 String newPhone)
                                 throws SQLException {

        Customer customer = customerMap.get(customerId);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        String sql =
                "UPDATE customers SET phone_number = ? " +
                "WHERE customer_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, newPhone);
        ps.setInt(2, customerId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            customer.setPhoneNumber(newPhone);

            customerMap.put(customerId, customer);

            System.out.println(
                    "Phone number updated successfully."
            );
        } else {
            System.out.println("Update failed.");
        }

        ps.close();
    }

    // 7. Insert customer into MySQL and TreeMap
    public void insertCustomer(Customer customer)
            throws SQLException {

        String sql = "INSERT INTO customers VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, customer.getCustomerId());
        ps.setString(2, customer.getCustomerName());
        ps.setString(3, customer.getPhoneNumber());
        ps.setString(4, customer.getCity());

        ps.executeUpdate();

        customerMap.put(customer.getCustomerId(), customer);

        System.out.println("Customer inserted successfully.");

        ps.close();
    }

    // 8. Display total number of customers
    public void displayCustomerCount() {
        System.out.println(
                "\nTotal customers: " + customerMap.size()
        );
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}
