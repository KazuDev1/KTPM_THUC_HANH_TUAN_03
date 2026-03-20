package ordermanagement;

public class GiftWrapDecorator extends OrderDecorator {
    private static final double GIFT_WRAP_FEE = 15.0;

    public GiftWrapDecorator(Order order) {
        super(order);
    }

    @Override
    public double getTotalPrice() {
        return super.getTotalPrice() + GIFT_WRAP_FEE;
    }

    @Override
    public String getStatusInfo() {
        return super.getStatusInfo() + " (Gift Wrapped!)";
    }
}
