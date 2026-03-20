package ordermanagement;

public class ProcessingState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("Order is already being processed.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Delivering order to customer...");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Order is being processed. Canceling order involves more steps...");
        order.setState(new CanceledState());
    }

    @Override
    public String getStatus() {
        return "Processing";
    }
}
