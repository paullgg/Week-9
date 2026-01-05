package Week9;

public class Contract_Employee extends Employee {
    private int workingDays;

    public Contract_Employee(int id, String name, double basicSalary, int workingDays) {
        super(id, name, basicSalary);
        this.workingDays = workingDays;
    }

    public double calculateTotalSalary() {
        return basicSalary * workingDays;
    }
}