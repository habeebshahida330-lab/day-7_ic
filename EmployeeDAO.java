import java.sql.*;

public class EmployeeDAO {

    private Connection con;

    public EmployeeDAO() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/workforce_db";
        String user = "root";
        String password = "admin@123";

        con = DriverManager.getConnection(url, user, password);
    }

    // INSERT department
    public void insertDepartment(Department d) throws SQLException {

        String query =
            "INSERT INTO departments VALUES (?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, d.getDepartmentId());
        ps.setString(2, d.getDepartmentName());

        ps.executeUpdate();

        System.out.println("Department inserted!");

        ps.close();
    }

    // INSERT employee
    public void insertEmployee(Employee e) throws SQLException {

        String query =
            "INSERT INTO employees " +
            "(employeeId, employeeName, salary, departmentId, employeeType) " +
            "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setDouble(3, e.getSalary());
        ps.setInt(4, e.getDepartment().getDepartmentId());
        ps.setString(5, e.getEmployeeType());

        ps.executeUpdate();

        System.out.println("Employee inserted!");

        ps.close();
    }

    // SELECT employees department-wise using JOIN
    public void displayEmployeesDepartmentWise()
            throws SQLException {

        String query =
            "SELECT e.employeeId, e.employeeName, e.salary, " +
            "e.employeeType, d.departmentName " +
            "FROM employees e " +
            "JOIN departments d " +
            "ON e.departmentId = d.departmentId " +
            "ORDER BY d.departmentName";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== EMPLOYEES DEPARTMENT-WISE =====");

        while (rs.next()) {

            System.out.println(
                "Employee ID: " + rs.getInt("employeeId"));

            System.out.println(
                "Employee Name: " + rs.getString("employeeName"));

            System.out.println(
                "Salary: " + rs.getDouble("salary"));

            System.out.println(
                "Type: " + rs.getString("employeeType"));

            System.out.println(
                "Department: " + rs.getString("departmentName"));

            System.out.println("-------------------------");
        }

        rs.close();
        st.close();
    }

    // SEARCH employee by ID
    public void searchEmployee(int employeeId)
            throws SQLException {

        String query =
            "SELECT e.employeeId, e.employeeName, e.salary, " +
            "e.employeeType, d.departmentName " +
            "FROM employees e " +
            "JOIN departments d " +
            "ON e.departmentId = d.departmentId " +
            "WHERE e.employeeId = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, employeeId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n===== EMPLOYEE FOUND =====");

            System.out.println(
                "ID: " + rs.getInt("employeeId"));

            System.out.println(
                "Name: " + rs.getString("employeeName"));

            System.out.println(
                "Salary: " + rs.getDouble("salary"));

            System.out.println(
                "Type: " + rs.getString("employeeType"));

            System.out.println(
                "Department: " + rs.getString("departmentName"));

        } else {
            System.out.println("Employee ID not found!");
        }

        rs.close();
        ps.close();
    }

    public void closeConnection() throws SQLException {
        con.close();
    }
}