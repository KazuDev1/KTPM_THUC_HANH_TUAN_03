package paymentsystem;

public class PendingState implements PaymentState {
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Processing payment state change...");
        context.setState(new SuccessState());
    }

    @Override
    public String getStatus() {
        return "PENDING";
    }
}
