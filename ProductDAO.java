
import java.sql.*;
import java.util.HashSet;

public class ProductDAO {

    private Connection con;

    private HashSet<String> categories = new HashSet<>();

    public ProductDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/product_hashset_db",
                "root",
                "admin@123"
        );

        System.out.println("Database connected successfully!");
    }

    // 1. Retrieve all product records and collect categories
    public void loadProducts() throws SQLException {

        categories.clear();

        String sql = "SELECT * FROM products";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\nAll Product Records");

        while (rs.next()) {

            int id = rs.getInt("product_id");
            String name = rs.getString("product_name");
            String category = rs.getString("category");
            double price = rs.getDouble("price");

            Product product = new Product(
                    id, name, category, price
            );

            product.displayDetails();

            // HashSet automatically avoids duplicates
            categories.add(category);
        }

        rs.close();
        st.close();
    }

    // 2. Display all unique categories
    public void displayCategories() {

        System.out.println("\nUnique Product Categories");

        for (String category : categories) {
            System.out.println(category);
        }
    }

    // 3. Search category using contains()
    public void searchCategory(String category) {

        if (categories.contains(category)) {
            System.out.println(
                    category + " category exists."
            );
        } else {
            System.out.println(
                    category + " category does not exist."
            );
        }
    }

    // 4. Add a new category
    public void addCategory(String category) {

        boolean added = categories.add(category);

        if (added) {
            System.out.println(
                    category + " category added."
            );
        } else {
            System.out.println(
                    category + " category already exists."
            );
        }
    }

    // 5. Remove a category using remove()
    public void removeCategory(String category) {

        boolean removed = categories.remove(category);

        if (removed) {
            System.out.println(
                    category + " category removed."
            );
        } else {
            System.out.println(
                    category + " category not found."
            );
        }
    }

    // 6. Display total unique categories using size()
    public void displayCategoryCount() {

        System.out.println(
                "\nTotal unique categories: " + categories.size()
        );
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}
