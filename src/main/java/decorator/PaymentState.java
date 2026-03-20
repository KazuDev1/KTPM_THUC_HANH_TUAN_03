package paymentsystem;

public interface PaymentState {
    void handle(PaymentContext context);
    String getStatus();
}
