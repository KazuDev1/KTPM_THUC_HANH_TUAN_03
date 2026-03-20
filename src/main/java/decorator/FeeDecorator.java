package paymentsystem;

public class FeeDecorator extends PaymentDecorator {
    private double fee;

    public FeeDecorator(PaymentStrategy payment, double fee) {
        super(payment);
        this.fee = fee;
    }

    @Override
    public void pay(double amount) {
        double total = amount + fee;
        System.out.println("Processing fee added: " + fee);
        super.pay(total);
    }
}
