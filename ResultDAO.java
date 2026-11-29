import java.sql.*;

public class ResultDAO implements ResultOperations {

    private Connection con;

    public ResultDAO() throws SQLException {

        String url =
            "jdbc:mysql://localhost:3306/examtrack_db";

        String user = "root";
        String password ="admin@123";

        con = DriverManager.getConnection(
            url, user, password
        );
    }

    // INSERT
    @Override
    public void insertResult(StudentResult student)
            throws SQLException {

        String query =
            "INSERT INTO exam_results " +
            "(resultId, studentId, studentName, subject, marks, result) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps =
            con.prepareStatement(query);

        ps.setInt(1, student.getResultId());
        ps.setInt(2, student.getStudentId());
        ps.setString(3, student.getStudentName());
        ps.setString(4, student.getSubject());
        ps.setInt(5, student.getMarks());
        ps.setString(6, student.getResult());

        ps.executeUpdate();

        System.out.println("Result inserted successfully!");

        ps.close();
    }

    // SELECT using student ID
    @Override
    public void retrieveByStudentId(int studentId)
            throws SQLException {

        String query =
            "SELECT * FROM exam_results WHERE studentId = ?";

        PreparedStatement ps =
            con.prepareStatement(query);

        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                "Result ID: " + rs.getInt("resultId"));

            System.out.println(
                "Student ID: " + rs.getInt("studentId"));

            System.out.println(
                "Student Name: " + rs.getString("studentName"));

            System.out.println(
                "Subject: " + rs.getString("subject"));

            System.out.println(
                "Marks: " + rs.getInt("marks"));

            System.out.println(
                "Result: " + rs.getString("result"));

            System.out.println("--------------------");
        }

        rs.close();
        ps.close();
    }

    // UPDATE marks
    @Override
    public void updateMarks(int resultId, int marks)
            throws SQLException {

        String status = marks >= 35 ? "Pass" : "Fail";

        String query =
            "UPDATE exam_results " +
            "SET marks = ?, result = ? WHERE resultId = ?";

        PreparedStatement ps =
            con.prepareStatement(query);

        ps.setInt(1, marks);
        ps.setString(2, status);
        ps.setInt(3, resultId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Marks updated successfully!");
        } else {
            System.out.println("Result ID not found!");
        }

        ps.close();
    }

    // SELECT students scoring above 80
    @Override
    public void displayAbove80()
            throws SQLException {

        String query =
            "SELECT * FROM exam_results WHERE marks > 80";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        System.out.println("\nStudents Scoring Above 80:");

        while (rs.next()) {

            System.out.println(
                rs.getString("studentName") +
                " - " + rs.getString("subject") +
                " - " + rs.getInt("marks"));
        }

        rs.close();
        st.close();
    }

    // AVG aggregate function
    @Override
    public void calculateAverage()
            throws SQLException {

        String query =
            "SELECT AVG(marks) AS averageMarks " +
            "FROM exam_results";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            System.out.println(
                "Average Marks: " +
                rs.getDouble("averageMarks"));
        }

        rs.close();
        st.close();
    }

    // MAX aggregate function
    @Override
    public void displayHighestMarks()
            throws SQLException {

        String query =
            "SELECT MAX(marks) AS highestMarks " +
            "FROM exam_results";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            System.out.println(
                "Highest Marks: " +
                rs.getInt("highestMarks"));
        }

        rs.close();
        st.close();
    }

    public void closeConnection() throws SQLException {
        con.close();
    }
}