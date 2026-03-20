package ordermanagement;

public class NewState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("Processing order: Checking information and packaging...");
        order.setState(new ProcessingState());
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Cannot deliver. Order must be processed first.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Canceling order and refunding...");
        order.setState(new CanceledState());
    }

    @Override
    public String getStatus() {
        return "New Order";
    }
}
