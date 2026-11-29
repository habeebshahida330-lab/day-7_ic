import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n===== EMPLOYEE SALARY MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Increment Salary by Percentage");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    Employee emp = new Employee(
                            id, name, designation,
                            salary, department);

                    dao.insertEmployee(emp);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee found = dao.searchEmployee(searchId);

                    dao.displayEmployee(found);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    dao.updateSalary(updateId, newSalary);

                    Employee updated = dao.searchEmployee(updateId);
                    dao.displayEmployee(updated);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int incrementId = sc.nextInt();

                    System.out.print("Enter Increment Percentage: ");
                    double percentage = sc.nextDouble();

                    dao.updateSalary(
                            incrementId, percentage, true);

                    Employee incremented =
                            dao.searchEmployee(incrementId);

                    dao.displayEmployee(incremented);
                    break;

                case 5:
                    System.out.println("Program ended.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}