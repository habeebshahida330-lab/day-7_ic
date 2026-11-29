import java.sql.*;

public class VehicleDAO {

    private Connection con;

    public VehicleDAO() throws SQLException {

        String url =
            "jdbc:mysql://localhost:3306/vehiclerent_db";

        String user = "root";
        String password = "admin@123";

        con = DriverManager.getConnection(url, user, password);
    }

    // INSERT vehicle
    public void insertVehicle(Vehicle v) throws SQLException {

        String query =
            "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, v.getVehicleId());
        ps.setString(2, v.getVehicleName());
        ps.setString(3, v.getVehicleType());
        ps.setDouble(4, v.getRentPerDay());
        ps.setString(5, v.getAvailability());

        ps.executeUpdate();

        System.out.println("Vehicle inserted successfully!");

        ps.close();
    }

    // Convert ResultSet row into a Vehicle object
    private Vehicle createVehicle(ResultSet rs)
            throws SQLException {

        int id = rs.getInt("vehicleId");
        String name = rs.getString("vehicleName");
        String type = rs.getString("vehicleType");
        double rent = rs.getDouble("rentPerDay");
        String availability = rs.getString("availability");

        if (type.equalsIgnoreCase("Car")) {
            return new Car(id, name, rent, availability);
        } else if (type.equalsIgnoreCase("Bike")) {
            return new Bike(id, name, rent, availability);
        } else if (type.equalsIgnoreCase("Truck")) {
            return new Truck(id, name, rent, availability);
        }

        return null;
    }

    // SELECT available vehicles
    public void displayAvailableVehicles()
            throws SQLException {

        String query =
            "SELECT * FROM vehicles WHERE availability = 'Available'";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== AVAILABLE VEHICLES =====");

        while (rs.next()) {

            Vehicle v = createVehicle(rs);

            if (v != null) {
                v.displayDetails();
                System.out.println("--------------------");
            }
        }

        rs.close();
        st.close();
    }

    // SEARCH vehicle by ID
    public Vehicle searchVehicle(int vehicleId)
            throws SQLException {

        String query =
            "SELECT * FROM vehicles WHERE vehicleId = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, vehicleId);

        ResultSet rs = ps.executeQuery();

        Vehicle v = null;

        if (rs.next()) {
            v = createVehicle(rs);
        }

        if (v != null) {
            System.out.println("\n===== VEHICLE FOUND =====");
            v.displayDetails();
        } else {
            System.out.println("Vehicle ID not found!");
        }

        rs.close();
        ps.close();

        return v;
    }

    // UPDATE availability when rented
    public void rentVehicle(int vehicleId)
            throws SQLException {

        String query =
            "UPDATE vehicles SET availability = 'Rented' " +
            "WHERE vehicleId = ? AND availability = 'Available'";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, vehicleId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Vehicle rented successfully!");
        } else {
            System.out.println("Vehicle not available or ID not found!");
        }

        ps.close();
    }

    public void closeConnection() throws SQLException {
        con.close();
    }
}