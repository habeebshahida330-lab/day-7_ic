import java.sql.SQLException;

public class VehicleRentalManagement {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            VehicleDAO dao = new VehicleDAO();

            // Create vehicle objects
            Vehicle v1 = new Car(
                101, "Swift", 2000, "Available"
            );

            Vehicle v2 = new Bike(
                102, "Honda Activa", 500, "Available"
            );

            Vehicle v3 = new Truck(
                103, "Tata Truck", 4000, "Available"
            );

            // 1. Insert vehicle details
            dao.insertVehicle(v1);
            dao.insertVehicle(v2);
            dao.insertVehicle(v3);

            // 2. Display available vehicles
            dao.displayAvailableVehicles();

            // 3. Search vehicle by ID
            Vehicle searched = dao.searchVehicle(101);

            // 4. Update availability when rented
            dao.rentVehicle(101);

            // 5. Calculate rental charges using polymorphism
            Vehicle[] vehicles = {v1, v2, v3};

            int days = 3;

            System.out.println("\n===== RENTAL CHARGES =====");

            for (Vehicle v : vehicles) {

                System.out.println(
                    "Vehicle: " + v.getVehicleName());

                System.out.println(
                    "Type: " + v.getVehicleType());

                System.out.println(
                    "Days: " + days);

                System.out.println(
                    "Total Rent: " + v.calculateRent(days));

                System.out.println("--------------------");
            }

            dao.closeConnection();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}