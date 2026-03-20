package paymentsystem;

public class PaymentContext {
    private PaymentState state;

    public PaymentContext() {
        this.state = new PendingState();
    }

    public void setState(PaymentState state) {
        this.state = state;
    }

    public void processPayment() {
        state.handle(this);
    }

    public String getCurrentStatus() {
        return state.getStatus();
    }
}
