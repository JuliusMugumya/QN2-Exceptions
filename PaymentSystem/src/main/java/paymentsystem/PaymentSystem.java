package paymentsystem;

public class PaymentSystem {

    private double balance = 1000;

    // withdraw method as required by question
    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds!");
        }

        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }

    public static void main(String[] args) {

        PaymentSystem ps = new PaymentSystem();

        // first attempt (should fail)
        try {
            ps.withdraw(1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // second attempt (should succeed)
        try {
            ps.withdraw(300);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}