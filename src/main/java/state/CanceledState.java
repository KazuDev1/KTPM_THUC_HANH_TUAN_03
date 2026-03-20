package ordermanagement;

public class CanceledState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("Cannot process a canceled order.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Cannot deliver a canceled order.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Order is already canceled.");
    }

    @Override
    public String getStatus() {
        return "Canceled";
    }
}
