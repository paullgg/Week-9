package Week9;

public class BankApp {
    public static void main(String[] args) {

        saving_account saving = new saving_account(
                101, "Ram", 50000, 5.0
        );

        System.out.println("---- Saving Account ----");
        saving.deposit(10000);
        System.out.println("Current Balance: " + saving.getbalance());
        System.out.println("Interest: " + saving.calculateinterest());

        current_account current = new current_account(
                201, "Shyam", 30000, 10000
        );

        System.out.println("\n---- Current Account ----");
        current.deposit(5000);
        System.out.println("Balance after deposit: " + current.getbalance());

        current.withdraw(38000);
        System.out.println("Balance after withdrawal: " + current.getbalance());
    }
}