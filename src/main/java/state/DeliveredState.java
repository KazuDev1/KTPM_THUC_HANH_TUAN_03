package ordermanagement;

public class DeliveredState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("Order already delivered. Cannot process again.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Order already delivered.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Order delivered. Cannot cancel. Try returning instead.");
    }

    @Override
    public String getStatus() {
        return "Delivered";
    }
}
