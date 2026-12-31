public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("KZ001", "Alikhan", 50000.0);
        System.out.println("Created: " + acc);

        acc.deposit(15000.0);
        acc.withdraw(10000.0);
        System.out.println("After transactions: " + acc);

        try {
            acc.withdraw(100000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }

        acc.closeAccount();
        System.out.println("Closed: " + acc);

        try {
            acc.deposit(5000.0);
        } catch (IllegalStateException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }
}