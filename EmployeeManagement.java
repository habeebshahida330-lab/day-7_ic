
public class EmployeeManagement {

    public static void main(String[] args) {

        EmployeeDAO dao = null;

        try {
            dao = new EmployeeDAO();

            // Retrieve records from database
            dao.loadEmployees();

            // Display using entrySet()
            dao.displayAllEmployees();

            // Search using get()
            dao.searchEmployee(103);

            // Check ID using containsKey()
            dao.checkEmployee(102);
            dao.checkEmployee(110);

            // Insert employee
            Employee emp = new Employee(
                    106, "Meena", "IT", 42000
            );

            dao.insertEmployee(emp);

            // Update salary in database and HashMap
            dao.updateSalary(101, 55000);

            // Display employees from IT department
            dao.displayByDepartment("IT");

            // Remove employee from HashMap
            dao.removeEmployee(105);

            // Display final HashMap
            dao.displayAllEmployees();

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
