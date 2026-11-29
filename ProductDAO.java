import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO implements ProductOperations {

    // 1. Add product
    @Override
    public void addProduct(Product product) {

        String query = "INSERT INTO products "
                + "(productId, productName, category, price, stockQuantity) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Add error: " + e.getMessage());
        }
    }

    // 2. View all products
    @Override
    public void viewProducts() {

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Product List ---");

            while (rs.next()) {
                displayProduct(rs);
            }

        } catch (SQLException e) {
            System.out.println("View error: " + e.getMessage());
        }
    }

    // 3. Search product by ID
    @Override
    public Product searchProduct(int productId) {

        String query = "SELECT * FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Product(
                            rs.getInt("productId"),
                            rs.getString("productName"),
                            rs.getString("category"),
                            rs.getDouble("price"),
                            rs.getInt("stockQuantity")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }

        return null;
    }

    // 4. Update product
    @Override
    public void updateProduct(Product product) {

        String query = "UPDATE products SET "
                + "productName = ?, category = ?, "
                + "price = ?, stockQuantity = ? "
                + "WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStockQuantity());
            ps.setInt(5, product.getProductId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    // 5. Delete product
    @Override
    public void deleteProduct(int productId) {

        String query = "DELETE FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }

    // 6. Display low-stock products
    @Override
    public void viewLowStockProducts() {

        String query = "SELECT * FROM products "
                + "WHERE stockQuantity < 10";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Low Stock Products ---");

            while (rs.next()) {
                displayProduct(rs);
            }

        } catch (SQLException e) {
            System.out.println("Low stock error: " + e.getMessage());
        }
    }

    // Display one product from ResultSet
    private void displayProduct(ResultSet rs)
            throws SQLException {

        System.out.println("Product ID: "
                + rs.getInt("productId"));

        System.out.println("Product Name: "
                + rs.getString("productName"));

        System.out.println("Category: "
                + rs.getString("category"));

        System.out.println("Price: "
                + rs.getDouble("price"));

        System.out.println("Stock Quantity: "
                + rs.getInt("stockQuantity"));

        System.out.println("------------------------");
    }
}