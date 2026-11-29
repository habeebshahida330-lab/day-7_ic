import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    private Connection con;

    private ArrayList<Student> studentList =
            new ArrayList<Student>();

    public StudentDAO() throws SQLException {

        String url =
            "jdbc:mysql://localhost:3306/campuslist_db";

        String user = "root";
        String password = "your_password";

        con = DriverManager.getConnection(url, user, password);
    }

    // INSERT student into MySQL and ArrayList
    public void insertStudent(Student s) throws SQLException {

        String query =
            "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setString(3, s.getDepartment());
        ps.setInt(4, s.getAge());
        ps.setDouble(5, s.getMarks());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            studentList.add(s);
            System.out.println("Student inserted successfully!");
        }

        ps.close();
    }

    // SELECT all students from MySQL into ArrayList
    public void loadStudents() throws SQLException {

        studentList.clear();

        String query = "SELECT * FROM students";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {

            Student s = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("age"),
                rs.getDouble("marks")
            );

            studentList.add(s);
        }

        rs.close();
        st.close();

        System.out.println("Students loaded into ArrayList!");
    }

    // Display all students using enhanced for loop
    public void displayAllStudents() {

        System.out.println("\n===== ALL STUDENTS =====");

        for (Student s : studentList) {
            s.displayDetails();
            System.out.println("--------------------");
        }
    }

    // Search student using ID from ArrayList
    public void searchStudent(int studentId) {

        boolean found = false;

        for (Student s : studentList) {

            if (s.getStudentId() == studentId) {

                System.out.println("\n===== STUDENT FOUND =====");

                s.displayDetails();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student ID not found!");
        }
    }

    // Display students by department
    public void displayByDepartment(String department) {

        System.out.println(
            "\n===== DEPARTMENT: " + department + " =====");

        boolean found = false;

        for (Student s : studentList) {

            if (s.getDepartment().equalsIgnoreCase(department)) {

                s.displayDetails();
                System.out.println("--------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No students in this department!");
        }
    }

    // UPDATE marks in MySQL and ArrayList
    public void updateMarks(int studentId, double marks)
            throws SQLException {

        String query =
            "UPDATE students SET marks = ? WHERE student_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, marks);
        ps.setInt(2, studentId);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            for (Student s : studentList) {

                if (s.getStudentId() == studentId) {

                    s.setMarks(marks);

                    System.out.println(
                        "Marks updated in database and ArrayList!");

                    break;
                }
            }

        } else {
            System.out.println("Student ID not found in database!");
        }

        ps.close();
    }

    // DELETE from MySQL, then remove from ArrayList
    public void deleteStudent(int studentId)
            throws SQLException {

        String query =
            "DELETE FROM students WHERE student_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, studentId);

        int rows = ps.executeUpdate();

        if (rows > 0) {

            for (Student s : studentList) {

                if (s.getStudentId() == studentId) {

                    studentList.remove(s);

                    System.out.println(
                        "Student deleted from database and ArrayList!");

                    break;
                }
            }

        } else {
            System.out.println("Student ID not found!");
        }

        ps.close();
    }

    // Display total students using size()
    public void displayTotalStudents() {

        System.out.println(
            "\nTotal Students: " + studentList.size());
    }

    public void closeConnection() throws SQLException {
        con.close();
    }
}