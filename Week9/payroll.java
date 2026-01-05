package Week9;

public class payroll {
    public static void main(String[] args) {

        Permanent_Employee pe =
                new Permanent_Employee(1, "Dorjee", 30000, 5000, 3000);

        System.out.println("Permanent Employee Details:");
        pe.displayEmployee();
        System.out.println("Total Salary: " + pe.calculateTotalSalary());

        Contract_Employee ce =
                new Contract_Employee(2, "Ghale", 24000, 25);

        System.out.println("\nContract Employee Details:");
        ce.displayEmployee();
        System.out.println("Total Salary: " + ce.calculateTotalSalary());
    }
}