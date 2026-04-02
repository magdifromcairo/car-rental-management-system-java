package crms.payment;

public interface Payable {
    boolean processPayment(double amount);
}