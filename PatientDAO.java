import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientDAO {

    // 1. Register patient
    public void registerPatient(Patient patient) {

        String query = "INSERT INTO patients "
                + "(patientId, patientName, age, disease, "
                + "doctorName, consultationFee) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, patient.getPatientId());
            ps.setString(2, patient.getName());
            ps.setInt(3, patient.getAge());
            ps.setString(4, patient.getDisease());
            ps.setString(5, patient.getDoctorName());
            ps.setDouble(6, patient.getConsultationFee());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient registered successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Register error: " + e.getMessage());
        }
    }

    // 2. Display all patients
    public void displayAllPatients() {

        String query = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Patients ---");

            while (rs.next()) {
                displayPatient(rs);
            }

        } catch (SQLException e) {
            System.out.println("Display error: " + e.getMessage());
        }
    }

    // 3. Search patient by ID
    public Patient searchPatient(int patientId) {

        String query = "SELECT * FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Patient(
                            rs.getInt("patientId"),
                            rs.getString("patientName"),
                            rs.getInt("age"),
                            rs.getString("disease"),
                            rs.getString("doctorName"),
                            rs.getDouble("consultationFee")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }

        return null;
    }

    // 4. Update doctor assignment
    public void updateDoctor(int patientId, String doctorName) {

        String query = "UPDATE patients SET doctorName = ? "
                + "WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, doctorName);
            ps.setInt(2, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor assignment updated!");
            } else {
                System.out.println("Patient ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    // 5. Delete patient
    public void deletePatient(int patientId) {

        String query = "DELETE FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }

    // Display patient from ResultSet
    private void displayPatient(ResultSet rs)
            throws SQLException {

        Patient patient = new Patient(
                rs.getInt("patientId"),
                rs.getString("patientName"),
                rs.getInt("age"),
                rs.getString("disease"),
                rs.getString("doctorName"),
                rs.getDouble("consultationFee")
        );

        patient.displayDetails();
    }
}