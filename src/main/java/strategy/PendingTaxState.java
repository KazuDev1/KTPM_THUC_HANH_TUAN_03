package taxcalculation;

public class PendingTaxState implements TaxState {
    @Override
    public void applyTax(ProductContext context) {
        System.out.println("Applying tax for product...");
        context.setState(new TaxAppliedState());
    }

    @Override
    public String getStatus() {
        return "Tax Calculation Pending";
    }
}
