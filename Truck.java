public class Truck extends Vehicle {

    public Truck(int id, String name, double rent,
                 String availability) {

        super(id, name, "Truck", rent, availability);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}