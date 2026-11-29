import java.sql.*;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class OrderDAO {
    private Connection con;

    private LinkedHashMap<Integer, Order> orderMap =
            new LinkedHashMap<>();

    private LinkedList<Order> pendingOrders =
            new LinkedList<>();

    public OrderDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/online_order_db",
            "root",
            "admin@123"
        );
    }

    // Retrieve all orders from MySQL
    public void loadOrders() throws SQLException {
        orderMap.clear();
        pendingOrders.clear();

        String sql = "SELECT * FROM orders";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Order order = new Order(
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("product_name"),
                rs.getDouble("total_amount"),
                rs.getString("order_status")
            );

            // LinkedHashMap maintains insertion order
            orderMap.put(order.getOrderId(), order);

            // Add pending orders to LinkedList
            if (order.getOrderStatus().equalsIgnoreCase("Pending")) {
                pendingOrders.add(order);
            }
        }

        rs.close();
        st.close();
    }

    // Display all orders in insertion order
    public void displayAllOrders() {
        System.out.println("\n----- ALL ORDERS -----");
        System.out.println(
            "ID | Customer | Product | Amount | Status"
        );

        for (Map.Entry<Integer, Order> entry : orderMap.entrySet()) {
            entry.getValue().displayOrder();
        }
    }

    // Display pending orders
    public void displayPendingOrders() {
        System.out.println("\n----- PENDING ORDERS -----");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }

        for (Order order : pendingOrders) {
            order.displayOrder();
        }
    }

    // Process the first pending order
    public void processFirstPendingOrder() throws SQLException {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders to process.");
            return;
        }

        // Remove the first pending order from the queue
        Order order = pendingOrders.removeFirst();

        String sql =
            "UPDATE orders SET order_status = ? WHERE order_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "Processed");
        ps.setInt(2, order.getOrderId());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            // Update order object in LinkedHashMap
            order.setOrderStatus("Processed");

            System.out.println(
                "Order " + order.getOrderId() + " processed successfully."
            );
        } else {
            System.out.println("Order not found in database.");
        }

        ps.close();
    }

    // Insert a new order into MySQL and LinkedHashMap
    public void insertOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, order.getOrderId());
        ps.setString(2, order.getCustomerName());
        ps.setString(3, order.getProductName());
        ps.setDouble(4, order.getTotalAmount());
        ps.setString(5, order.getOrderStatus());

        ps.executeUpdate();

        orderMap.put(order.getOrderId(), order);

        if (order.getOrderStatus().equalsIgnoreCase("Pending")) {
            pendingOrders.add(order);
        }

        System.out.println("Order inserted successfully.");
        ps.close();
    }

    // Delete an order from MySQL and collections
    public void deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM orders WHERE order_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, orderId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            orderMap.remove(orderId);

            pendingOrders.removeIf(
                order -> order.getOrderId() == orderId
            );

            System.out.println("Order deleted successfully.");
        } else {
            System.out.println("Order ID not found.");
        }

        ps.close();
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}