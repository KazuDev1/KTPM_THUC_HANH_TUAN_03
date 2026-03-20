package taxcalculation;

public class TaxAppliedState implements TaxState {
    @Override
    public void applyTax(ProductContext context) {
        System.out.println("Tax already applied.");
    }

    @Override
    public String getStatus() {
        return "Tax Applied Fully";
    }
}
