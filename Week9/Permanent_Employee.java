package Week9;

public class Permanent_Employee extends Employee {
    private double hra;
    private double da;

    public Permanent_Employee(int id, String name, double basicSalary, double hra, double da) {
        super(id, name, basicSalary);
        this.hra = hra;
        this.da = da;
    }

    public double calculateTotalSalary() {
        return basicSalary + hra + da;
    }
}