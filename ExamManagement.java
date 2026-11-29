import java.sql.SQLException;

public class ExamManagement {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Polymorphism
            ResultOperations dao = new ResultDAO();

            // 1. Insert student results
            StudentResult s1 = new StudentResult(
                1, 101, "Ravi", "Java", 90, "Pass"
            );

            StudentResult s2 = new StudentResult(
                2, 102, "Priya", "Python", 85, "Pass"
            );

            StudentResult s3 = new StudentResult(
                3, 103, "Arun", "DBMS", 75, "Pass"
            );

            StudentResult s4 = new StudentResult(
                4, 104, "Sneha", "Java", 95, "Pass"
            );

            dao.insertResult(s1);
            dao.insertResult(s2);
            dao.insertResult(s3);
            dao.insertResult(s4);

            // 2. Retrieve marks using student ID
            System.out.println("\nStudent Result:");

            dao.retrieveByStudentId(101);

            // 3. Update examination marks
            dao.updateMarks(1, 98);

            // 4. Display students scoring above 80
            dao.displayAbove80();

            // 5. Calculate average marks
            dao.calculateAverage();

            // 6. Display highest marks
            dao.displayHighestMarks();

            ((ResultDAO) dao).closeConnection();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}