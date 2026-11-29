public class OrderManagement {
    public static void main(String[] args) {
        OrderDAO dao = null;

        try {
            dao = new OrderDAO();

            // Retrieve orders from MySQL
            dao.loadOrders();

            // Display all orders
            dao.displayAllOrders();

            // Display pending orders
            dao.displayPendingOrders();

            // Process the first pending order
            dao.processFirstPendingOrder();

            // Display orders after processing
            dao.displayAllOrders();

            // Display remaining pending orders
            dao.displayPendingOrders();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (dao != null) {
                    dao.closeConnection();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}