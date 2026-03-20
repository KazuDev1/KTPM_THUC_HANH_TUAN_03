package ordermanagement;

public abstract class OrderDecorator extends Order {
    protected Order decoratedOrder;

    public OrderDecorator(Order decoratedOrder) {
        super(decoratedOrder.getTotalPrice());
        this.decoratedOrder = decoratedOrder;
    }

    @Override
    public double getTotalPrice() {
        return decoratedOrder.getTotalPrice();
    }

    @Override
    public void setTotalPrice(double price) {
        decoratedOrder.setTotalPrice(price);
    }

    @Override
    public OrderState getState() {
        return decoratedOrder.getState();
    }

    @Override
    public void setState(OrderState state) {
        decoratedOrder.setState(state);
    }
}
