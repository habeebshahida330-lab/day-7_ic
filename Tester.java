public class Tester extends Employee {

    public Tester(int id, String name, double salary,
                  Department department) {

        super(id, name, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.08;
    }
}