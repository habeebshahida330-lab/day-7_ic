import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ProductDAO {

    private Connection con;

    private ArrayList<Product> productList =
            new ArrayList<>();

    private HashMap<Integer, Double> priceMap =
            new HashMap<>();

    public ProductDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/product_price_db",
                "root",
                "admin@123"
        );

        System.out.println("Database connected successfully!");
    }

    // 1. Retrieve all products and store in collections
    public void loadProducts() throws SQLException {

        productList.clear();
        priceMap.clear();

        String sql = "SELECT * FROM products";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            int id = rs.getInt("product_id");
            String name = rs.getString("product_name");
            double price = rs.getDouble("price");
            int stock = rs.getInt("stock_quantity");

            Product product =
                    new Product(id, name, price, stock);

            // Store complete product in ArrayList
            productList.add(product);

            // Store product ID and price in HashMap
            priceMap.put(id, price);
        }

        rs.close();
        st.close();
    }

    // 2. Display all products using ArrayList
    public void displayAllProducts() {

        System.out.println("\nAll Products");

        for (Product product : productList) {
            product.displayDetails();
        }
    }

    // 3. Search product price using HashMap
    public void searchProductPrice(int productId) {

        Double price = priceMap.get(productId);

        if (price != null) {
            System.out.println(
                    "Product ID: " + productId +
                    ", Price: Rs. " + price
            );
        } else {
            System.out.println("Product not found.");
        }
    }

    // 4. Display products costing more than Rs. 5000
    public void displayProductsAbove5000() {

        System.out.println("\nProducts Above Rs. 5000");

        for (Product product : productList) {

            if (product.getPrice() > 5000) {
                product.displayDetails();
            }
        }
    }

    // 5. Update price in MySQL and both collections
    public void updateProductPrice(int productId,
                                   double newPrice)
                                   throws SQLException {

        String sql =
                "UPDATE products SET price = ? WHERE product_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, newPrice);
        ps.setInt(2, productId);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            // Update matching Product object in ArrayList
            for (Product product : productList) {

                if (product.getProductId() == productId) {
                    product.setPrice(newPrice);
                    break;
                }
            }

            // Update price in HashMap
            priceMap.put(productId, newPrice);

            System.out.println("Product price updated successfully.");

        } else {
            System.out.println("Product not found in database.");
        }

        ps.close();
    }

    // 6. Display final product list
    public void displayFinalProducts() {

        System.out.println("\nFinal Product List");

        for (Product product : productList) {
            product.displayDetails();
        }
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}