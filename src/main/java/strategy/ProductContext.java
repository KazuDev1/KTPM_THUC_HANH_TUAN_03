package taxcalculation;

public class ProductContext {
    private TaxState state;
    private Product product;

    public ProductContext(Product product) {
        this.product = product;
        this.state = new PendingTaxState();
    }

    public void setState(TaxState state) {
        this.state = state;
    }

    public void applyTax() {
        state.applyTax(this);
    }

    public String getStatus() {
        return state.getStatus();
    }

    public Product getProduct() {
        return product;
    }
}
