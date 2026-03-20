package taxcalculation;

public class SpecialTaxStrategy implements TaxStrategy {
    @Override
    public double calculateTax(double price) {
        return price * 0.30; // 30% for luxury
    }
}
