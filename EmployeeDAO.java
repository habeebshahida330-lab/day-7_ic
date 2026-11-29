import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    // 1. Insert employee
    public void insertEmployee(Employee emp) {

        String query = "INSERT INTO employees "
                + "(employeeId, employeeName, designation, salary, department) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getEmployeeName());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    // 2. Search employee by ID
    public Employee searchEmployee(int employeeId) {

        String query = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Employee emp = new Employee(
                            rs.getInt("employeeId"),
                            rs.getString("employeeName"),
                            rs.getString("designation"),
                            rs.getDouble("salary"),
                            rs.getString("department")
                    );

                    return emp;
                }
            }

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }

        return null;
    }

    // 3. Update salary using new salary
    public void updateSalary(int employeeId, double newSalary) {

        String query = "UPDATE employees SET salary = ? "
                + "WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    // 4. Overloaded method: Update salary by percentage
    public void updateSalary(int employeeId,
                             double percentage,
                             boolean isPercentage) {

        Employee emp = searchEmployee(employeeId);

        if (emp == null) {
            System.out.println("Employee ID not found.");
            return;
        }

        double oldSalary = emp.getSalary();

        double newSalary = oldSalary
                + (oldSalary * percentage / 100);

        updateSalary(employeeId, newSalary);
    }

    // 5. Display employee details
    public void displayEmployee(Employee emp) {

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("\n--- Employee Details ---");
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Name: " + emp.getEmployeeName());
        System.out.println("Designation: " + emp.getDesignation());
        System.out.println("Salary: " + emp.getSalary());
        System.out.println("Department: " + emp.getDepartment());
    }
}