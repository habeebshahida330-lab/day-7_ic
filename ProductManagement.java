public class ProductManagement {

    public static void main(String[] args) {

        ProductDAO dao = null;

        try {
            dao = new ProductDAO();

            // Retrieve products from MySQL
            dao.loadProducts();

            // Display all products using ArrayList
            dao.displayAllProducts();

            // Search price using HashMap
            dao.searchProductPrice(102);
            dao.searchProductPrice(110);

            // Display products costing more than Rs. 5000
            dao.displayProductsAbove5000();

            // Update product price in database and collections
            dao.updateProductPrice(102, 30000);

            // Display final product list
            dao.displayFinalProducts();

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