package ordermanagement;

public class SlowShipping implements ShippingStrategy {
    @Override
    public double calculate(double basePrice) {
        return basePrice * 0.05 + 5.0; // 5% + $5 flat
    }
}
