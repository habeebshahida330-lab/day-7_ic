
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class EmployeeDAO {

    private Connection con;

    private HashMap<Integer, Employee> employeeMap =
            new HashMap<>();

    public EmployeeDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_hashmap_db",
                "root",
                "admin@123"
        );

        System.out.println("Database connected successfully!");
    }

    // 1. Retrieve all employees and store in HashMap
    public void loadEmployees() throws SQLException {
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

            employeeMap.put(id, emp);
        }

        rs.close();
        st.close();
    }

    // 2. Display all employees using entrySet()
    public void displayAllEmployees() {
        System.out.println("\nAll Employee Details");

        for (Map.Entry<Integer, Employee> entry
                : employeeMap.entrySet()) {

            System.out.println("Key: " + entry.getKey());
            entry.getValue().displayDetails();
        }
    }

    // 3. Search employee using get()
    public void searchEmployee(int employeeId) {
        Employee emp = employeeMap.get(employeeId);

        if (emp != null) {
            System.out.println("\nEmployee Found:");
            emp.displayDetails();
        } else {
            System.out.println("Employee not found.");
        }
    }

    // 4. Check employee ID using containsKey()
    public void checkEmployee(int employeeId) {
        if (employeeMap.containsKey(employeeId)) {
            System.out.println(
                    "Employee ID " + employeeId + " exists."
            );
        } else {
            System.out.println(
                    "Employee ID " + employeeId + " does not exist."
            );
        }
    }

    // 5. Insert employee into database and HashMap
    public void insertEmployee(Employee emp) throws SQLException {
        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, emp.getEmployeeId());
        ps.setString(2, emp.getEmployeeName());
        ps.setString(3, emp.getDepartment());
        ps.setDouble(4, emp.getSalary());

        ps.executeUpdate();

        employeeMap.put(emp.getEmployeeId(), emp);

        System.out.println("Employee inserted successfully.");

        ps.close();
    }

    // 6. Update salary in database and HashMap
    public void updateSalary(int employeeId,
                             double newSalary) throws SQLException {

        Employee emp = employeeMap.get(employeeId);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        String sql =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, newSalary);
        ps.setInt(2, employeeId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            emp.setSalary(newSalary);
            employeeMap.put(employeeId, emp);

            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Salary update failed.");
        }

        ps.close();
    }

    // 7. Remove employee using HashMap remove()
    public void removeEmployee(int employeeId) {
        Employee removed = employeeMap.remove(employeeId);

        if (removed != null) {
            System.out.println("Employee removed from HashMap.");
        } else {
            System.out.println("Employee ID not found.");
        }
    }

    // 8. Display employees by department
    public void displayByDepartment(String department) {
        System.out.println(
                "\nEmployees in " + department + " department:"
        );

        boolean found = false;

        for (Map.Entry<Integer, Employee> entry
                : employeeMap.entrySet()) {

            Employee emp = entry.getValue();

            if (emp.getDepartment().equalsIgnoreCase(department)) {
                emp.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees in this department.");
        }
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}
