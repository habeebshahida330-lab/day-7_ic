import java.sql.*;

public class OrderManagement {

    static final String URL =
        "jdbc:mysql://localhost:3306/shopnest_db";

    static final String USER = "root";
    static final String PASSWORD = "admin@123";

    public static void main(String[] args) {

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database connected successfully!");

            // 1. Create Customer object
            Customer customer =
                new Customer(101, "Shahida", "shahida@gmail.com");

            // 2. Create Product object
            Product product =
                new Product(201, "Laptop", 55000.00);

            // 3. Insert customer
            String customerQuery =
                "INSERT INTO shopnest_customers " +
                "(customer_id, customer_name, email) VALUES (?, ?, ?)";

            PreparedStatement ps1 =
                con.prepareStatement(customerQuery);

            ps1.setInt(1, customer.getCustomerId());
            ps1.setString(2, customer.getCustomerName());
            ps1.setString(3, customer.getEmail());

            ps1.executeUpdate();

            System.out.println("Customer inserted successfully!");

            // 4. Insert product
            String productQuery =
                "INSERT INTO shopnest_products " +
                "(product_id, product_name, price) VALUES (?, ?, ?)";

            PreparedStatement ps2 =
                con.prepareStatement(productQuery);

            ps2.setInt(1, product.getProductId());
            ps2.setString(2, product.getProductName());
            ps2.setDouble(3, product.getPrice());

            ps2.executeUpdate();

            System.out.println("Product inserted successfully!");

            // 5. Create Order object using composition
            Order order =
                new Order(301, customer, product, 2);

            // 6. Insert order into database
            String orderQuery =
                "INSERT INTO shopnest_orders " +
                "(order_id, customer_id, product_id, quantity, total_amount) " +
                "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps3 =
                con.prepareStatement(orderQuery);

            ps3.setInt(1, order.getOrderId());
            ps3.setInt(2, order.getCustomer().getCustomerId());
            ps3.setInt(3, order.getProduct().getProductId());
            ps3.setInt(4, order.getQuantity());
            ps3.setDouble(5, order.getTotalAmount());

            ps3.executeUpdate();

            System.out.println("Order inserted successfully!");

            // 7. Retrieve order details using JOIN
            String selectQuery =
                "SELECT c.customer_name, p.product_name, " +
                "o.quantity, o.total_amount " +
                "FROM shopnest_orders o " +
                "JOIN shopnest_customers c " +
                "ON o.customer_id = c.customer_id " +
                "JOIN shopnest_products p " +
                "ON o.product_id = p.product_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\n===== ORDER DETAILS =====");

            while (rs.next()) {
                System.out.println(
                    "Customer Name: " +
                    rs.getString("customer_name"));

                System.out.println(
                    "Product Name: " +
                    rs.getString("product_name"));

                System.out.println(
                    "Quantity: " +
                    rs.getInt("quantity"));

                System.out.println(
                    "Total Amount: " +
                    rs.getDouble("total_amount"));

                System.out.println("----------------------");
            }

            // 8. Close connection
            rs.close();
            st.close();
            ps1.close();
            ps2.close();
            ps3.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}