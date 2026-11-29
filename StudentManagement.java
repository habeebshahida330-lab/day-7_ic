import java.sql.SQLException;

public class StudentManagement {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            StudentDAO dao = new StudentDAO();

            // 1. Retrieve students from MySQL
            dao.loadStudents();

            // 2. Display all students
            dao.displayAllStudents();

            // 3. Search student by ID
            dao.searchStudent(101);

            // 4. Display students belonging to CSE
            dao.displayByDepartment("CSE");

            // 5. Insert a new student
            Student s5 = new Student(
                105, "Kiran", "CSE", 21, 82.5
            );

            dao.insertStudent(s5);

            // 6. Update student marks
            dao.updateMarks(101, 95.0);

            // 7. Delete student
            dao.deleteStudent(104);

            // 8. Display updated ArrayList
            dao.displayAllStudents();

            // 9. Display total number of students
            dao.displayTotalStudents();

            dao.closeConnection();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}