
public class StudentManagement {

    public static void main(String[] args) {

        StudentDAO dao = null;

        try {
            dao = new StudentDAO();

            // Retrieve student names from database
            dao.loadStudentNames();

            // Display unique names
            dao.displayStudentNames();

            // Search using contains()
            dao.searchStudent("Ravi");
            dao.searchStudent("Meena");

            // Add a new name
            dao.addStudentName("Meena");

            // Try adding duplicate name
            dao.addStudentName("Ravi");

            // Remove a name
            dao.removeStudentName("Kiran");

            // Insert a new student into MySQL
            Student student = new Student(
                    107, "Nisha", "CSE"
            );

            dao.insertStudent(student);

            // Display names after changes
            dao.displayStudentNames();

            // Display total unique names
            dao.displayUniqueCount();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (dao != null) {
                    dao.closeConnection();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
