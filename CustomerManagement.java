
public class CustomerManagement {

    public static void main(String[] args) {

        CustomerDAO dao = null;

        try {
            dao = new CustomerDAO();

            // Retrieve customer records from database
            dao.loadCustomers();

            // Display customers in ascending ID order
            dao.displayAllCustomers();

            // Search customer using ID
            dao.searchCustomer(103);

            // Display first and last customer
            dao.displayFirstCustomer();
            dao.displayLastCustomer();

            // Update phone number in database and TreeMap
            dao.updatePhoneNumber(102, "9998887776");

            // Insert a new customer
            Customer newCustomer = new Customer(
                    106, "Meena", "9876543215", "Delhi"
            );

            dao.insertCustomer(newCustomer);

            // Display all customers after changes
            dao.displayAllCustomers();

            // Display total customers
            dao.displayCustomerCount();

            // Display first and last customer again
            dao.displayFirstCustomer();
            dao.displayLastCustomer();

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
