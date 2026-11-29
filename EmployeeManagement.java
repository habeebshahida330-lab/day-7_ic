
public class EmployeeManagement {

    public static void main(String[] args) {

        EmployeeDAO dao = null;

        try {
            dao = new EmployeeDAO();

            // Retrieve employee records
            dao.loadEmployees();

            // Display salaries in ascending employee ID order
            dao.displayAllSalaries();

            // Search employee salary
            dao.searchSalary(103);
            dao.searchSalary(110);

            // Highest and lowest salary
            dao.displayHighestSalary();
            dao.displayLowestSalary();

            // Average salary
            dao.displayAverageSalary();

            // Employees earning above Rs. 50000
            dao.displayAbove50000();

            // Update salary in database and TreeMap
            dao.updateSalary(102, 65000);

            // Display final records
            dao.displayFinalRecords();

            // Display updated average salary
            dao.displayAverageSalary();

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
