package paymentsystem;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " via Credit Card successful.");
    }
}
