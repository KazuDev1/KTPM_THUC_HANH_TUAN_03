package ordermanagement;

public interface OrderState {
    void processOrder(Order order);
    void deliverOrder(Order order);
    void cancelOrder(Order order);
    String getStatus();
}
