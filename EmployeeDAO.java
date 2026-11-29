
import java.sql.*;
import java.util.TreeMap;
import java.util.Map;
import java.util.Collections;

public class EmployeeDAO {

    private Connection con;

    private TreeMap<Integer, Double> salaryMap =
            new TreeMap<>();

    private TreeMap<Integer, Employee> employeeMap =
            new TreeMap<>();

    public EmployeeDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_salary_db",
                "root",
                "admin@123"
        );

        System.out.println("Database connected successfully!");
    }

    // 1. Retrieve employee records from MySQL
    public void loadEmployees() throws SQLException {

        salaryMap.clear();
        employeeMap.clear();

        String sql = "SELECT * FROM employees";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("employee_id");
            String name = rs.getString("employee_name");
            String department = rs.getString("department");
            double salary = rs.getDouble("salary");

            Employee emp = new Employee(
                    id, name, department, salary
            );

            // Store ID and salary in TreeMap
            salaryMap.put(id, salary);

            // Store full employee object for display
            employeeMap.put(id, emp);
        }

        rs.close();
        st.close();
    }

    // 2. Display salaries in ascending employee ID order
    public void displayAllSalaries() {

        System.out.println("\nEmployee Salary Records");

        for (Map.Entry<Integer, Double> entry
                : salaryMap.entrySet()) {

            System.out.println(
                    "Employee ID: " + entry.getKey() +
                    ", Salary: Rs. " + entry.getValue()
            );
        }
    }

    // 3. Search employee salary
    public void searchSalary(int employeeId) {

        Double salary = salaryMap.get(employeeId);

        if (salary != null) {
            System.out.println(
                    "Employee ID: " + employeeId +
                    ", Salary: Rs. " + salary
            );
        } else {
            System.out.println("Employee not found.");
        }
    }

    // 4. Find highest salary using Java Collections
    public void displayHighestSalary() {

        if (!salaryMap.isEmpty()) {
            double highest =
                    Collections.max(salaryMap.values());

            System.out.println(
                    "\nHighest Salary: Rs. " + highest
            );
        }
    }

    // 5. Find lowest salary using Java Collections
    public void displayLowestSalary() {

        if (!salaryMap.isEmpty()) {
            double lowest =
                    Collections.min(salaryMap.values());

            System.out.println(
                    "Lowest Salary: Rs. " + lowest
            );
        }
    }

    // 6. Calculate average salary using collection values
    public void displayAverageSalary() {

        if (!salaryMap.isEmpty()) {

            double total = 0;

            for (double salary : salaryMap.values()) {
                total += salary;
            }

            double average = total / salaryMap.size();

            System.out.println(
                    "Average Salary: Rs. " + average
            );
        }
    }

    // 7. Display employees earning above Rs. 50000
    public void displayAbove50000() {

        System.out.println(
                "\nEmployees Earning Above Rs. 50000"
        );

        for (Employee emp : employeeMap.values()) {

            if (emp.getSalary() > 50000) {
                emp.displayDetails();
            }
        }
    }

    // 8. Update salary in MySQL and TreeMap
    public void updateSalary(int employeeId,
                             double newSalary)
                             throws SQLException {

        if (!salaryMap.containsKey(employeeId)) {
            System.out.println("Employee not found.");
            return;
        }

        String sql =
                "UPDATE employees SET salary = ? " +
                "WHERE employee_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, newSalary);
        ps.setInt(2, employeeId);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            // Update salary in TreeMap
            salaryMap.put(employeeId, newSalary);

            // Update salary in Employee object
            Employee emp = employeeMap.get(employeeId);
            emp.setSalary(newSalary);

            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Salary update failed.");
        }

        ps.close();
    }

    // 9. Display final employee salary records
    public void displayFinalRecords() {
        System.out.println("\nFinal Employee Salary Records");
        displayAllSalaries();
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}
