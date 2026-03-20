package taxcalculation;

public interface TaxState {
    void applyTax(ProductContext context);
    String getStatus();
}
