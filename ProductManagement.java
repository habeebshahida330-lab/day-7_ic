
public class ProductManagement {

    public static void main(String[] args) {

        ProductDAO dao = null;

        try {
            dao = new ProductDAO();

            // Retrieve products and collect categories
            dao.loadProducts();

            // Display unique categories
            dao.displayCategories();

            // Search category
            dao.searchCategory("Electronics");
            dao.searchCategory("Toys");

            // Add new category
            dao.addCategory("Toys");

            // Try adding duplicate category
            dao.addCategory("Electronics");

            // Remove category
            dao.removeCategory("Books");

            // Display categories after changes
            dao.displayCategories();

            // Display total unique categories
            dao.displayCategoryCount();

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
