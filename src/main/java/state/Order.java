package ordermanagement;

public class Order {
    private OrderState state;
    private double totalPrice;
    private ShippingStrategy shippingStrategy;

    public Order(double price) {
        this.totalPrice = price;
        this.state = new NewState(); // Initial state
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public OrderState getState() {
        return state;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setShippingStrategy(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    public double calculateTotalCost() {
        double cost = totalPrice;
        if (shippingStrategy != null) {
            cost += shippingStrategy.calculate(totalPrice);
        }
        return cost;
    }

    // Delegation of behavior to the current state
    public void process() {
        state.processOrder(this);
    }

    public void deliver() {
        state.deliverOrder(this);
    }

    public void cancel() {
        state.cancelOrder(this);
    }

    public String getStatusInfo() {
        return "Current order status: " + state.getStatus();
    }
}
