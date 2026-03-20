package ordermanagement;

public class FastShipping implements ShippingStrategy {
    @Override
    public double calculate(double basePrice) {
        return basePrice * 0.15 + 20.0; // 15% + $20 flat
    }
}
