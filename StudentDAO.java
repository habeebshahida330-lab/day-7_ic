import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Insert student details
    public void insertStudent(Student student) {

        String query = "INSERT INTO students "
                + "(studentId, studentName, age, department, email) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getDepartment());
            ps.setString(5, student.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    // Display all students
    public void displayAllStudents() {

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Student Details ---");

            while (rs.next()) {

                System.out.println("Student ID: "
                        + rs.getInt("studentId"));

                System.out.println("Student Name: "
                        + rs.getString("studentName"));

                System.out.println("Age: "
                        + rs.getInt("age"));

                System.out.println("Department: "
                        + rs.getString("department"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("Display error: " + e.getMessage());
        }
    }
}