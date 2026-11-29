import java.sql.SQLException;

public interface ResultOperations {

    void insertResult(StudentResult student)
            throws SQLException;

    void retrieveByStudentId(int studentId)
            throws SQLException;

    void updateMarks(int resultId, int marks)
            throws SQLException;

    void displayAbove80()
            throws SQLException;

    void calculateAverage()
            throws SQLException;

    void displayHighestMarks()
            throws SQLException;
}