public class Bike extends Vehicle {

    public Bike(int id, String name, double rent,
                String availability) {

        super(id, name, "Bike", rent, availability);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}