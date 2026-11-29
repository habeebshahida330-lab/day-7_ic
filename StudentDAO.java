
import java.sql.*;
import java.util.LinkedHashSet;

public class StudentDAO {

    private Connection con;

    private LinkedHashSet<String> studentNames =
            new LinkedHashSet<>();

    public StudentDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_linkedhashset_db",
                "root",
                "admin@123"
        );

        System.out.println("Database connected successfully!");
    }

    // 1. Retrieve student names from MySQL
    public void loadStudentNames() throws SQLException {

        studentNames.clear();

        String sql = "SELECT student_name FROM students";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            String name = rs.getString("student_name");

            // Duplicate names are automatically ignored
            studentNames.add(name);
        }

        rs.close();
        st.close();
    }

    // 2. Display all unique names in insertion order
    public void displayStudentNames() {

        System.out.println("\nUnique Student Names");

        for (String name : studentNames) {
            System.out.println(name);
        }
    }

    // 3. Search student name using contains()
    public void searchStudent(String name) {

        if (studentNames.contains(name)) {
            System.out.println(name + " exists.");
        } else {
            System.out.println(name + " does not exist.");
        }
    }

    // 4. Add a new student name
    public void addStudentName(String name) {

        boolean added = studentNames.add(name);

        if (added) {
            System.out.println(name + " added successfully.");
        } else {
            System.out.println(name + " already exists.");
        }
    }

    // 5. Remove a student name
    public void removeStudentName(String name) {

        boolean removed = studentNames.remove(name);

        if (removed) {
            System.out.println(name + " removed successfully.");
        } else {
            System.out.println(name + " not found.");
        }
    }

    // 6. Display total unique names
    public void displayUniqueCount() {

        System.out.println(
                "\nTotal unique student names: "
                + studentNames.size()
        );
    }

    // 7. Insert a student record into MySQL
    public void insertStudent(Student student)
            throws SQLException {

        String sql = "INSERT INTO students VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, student.getStudentId());
        ps.setString(2, student.getStudentName());
        ps.setString(3, student.getDepartment());

        ps.executeUpdate();

        // Add name to LinkedHashSet
        studentNames.add(student.getStudentName());

        System.out.println("Student inserted successfully.");

        ps.close();
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}
