package crms.payment;

public class PaymentProcessor implements Payable {

    @Override
    public boolean processPayment(double amount) {
        if (amount > 0) {
            System.out.println("Payment of $" + amount + " processed successfully.");
            return true;
        }
        return false;
    }
}