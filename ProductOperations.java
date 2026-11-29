import java.util.List;

public interface ProductOperations {

    void addProduct(Product product);

    void viewProducts();

    Product searchProduct(int productId);

    void updateProduct(Product product);

    void deleteProduct(int productId);

    void viewLowStockProducts();
}