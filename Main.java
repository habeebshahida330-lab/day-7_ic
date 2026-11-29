import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductOperations dao = new ProductDAO();

        while (true) {

            System.out.println("\n===== PRODUCT INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. View Low Stock Products");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int quantity = sc.nextInt();

                    Product product = new Product(
                            id, name, category, price, quantity);

                    dao.addProduct(product);
                    break;

                case 2:
                    dao.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int searchId = sc.nextInt();

                    Product found = dao.searchProduct(searchId);

                    if (found != null) {
                        System.out.println("\nProduct Found:");
                        System.out.println("ID: " + found.getProductId());
                        System.out.println("Name: " + found.getProductName());
                        System.out.println("Category: " + found.getCategory());
                        System.out.println("Price: " + found.getPrice());
                        System.out.println("Stock: " + found.getStockQuantity());
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Product Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    System.out.print("Enter New Stock Quantity: ");
                    int newQuantity = sc.nextInt();

                    Product updatedProduct = new Product(
                            updateId, newName, newCategory,
                            newPrice, newQuantity);

                    dao.updateProduct(updatedProduct);
                    break;

                case 5:
                    System.out.print("Enter Product ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteProduct(deleteId);
                    break;

                case 6:
                    dao.viewLowStockProducts();
                    break;

                case 7:
                    System.out.println("Program ended.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}