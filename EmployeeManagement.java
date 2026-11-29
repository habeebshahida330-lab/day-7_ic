import java.sql.SQLException;

public class EmployeeManagement {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            EmployeeDAO dao = new EmployeeDAO();

            // Create departments
            Department d1 = new Department(1, "Development");
            Department d2 = new Department(2, "Testing");
            Department d3 = new Department(3, "Management");

            // Insert departments
            dao.insertDepartment(d1);
            dao.insertDepartment(d2);
            dao.insertDepartment(d3);

            // Create employee objects
            Employee e1 = new Developer(
                101, "Ravi", 50000, d1
            );

            Employee e2 = new Tester(
                102, "Priya", 40000, d2
            );

            Employee e3 = new Manager(
                103, "Arun", 80000, d3
            );

            // Insert employees
            dao.insertEmployee(e1);
            dao.insertEmployee(e2);
            dao.insertEmployee(e3);

            // Display department-wise employees
            dao.displayEmployeesDepartmentWise();

            // Search employee by ID
            dao.searchEmployee(101);

            // Polymorphism: calculate bonuses
            Employee[] employees = {e1, e2, e3};

            System.out.println("\n===== EMPLOYEE BONUSES =====");

            for (Employee e : employees) {

                System.out.println(
                    "Employee: " + e.getEmployeeName());

                System.out.println(
                    "Type: " + e.getEmployeeType());

                System.out.println(
                    "Bonus: " + e.calculateBonus());

                System.out.println("----------------------");
            }

            dao.closeConnection();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}