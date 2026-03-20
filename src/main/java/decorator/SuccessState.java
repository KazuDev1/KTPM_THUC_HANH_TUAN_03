package paymentsystem;

public class SuccessState implements PaymentState {
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Payment already successful.");
    }

    @Override
    public String getStatus() {
        return "SUCCESS";
    }
}
