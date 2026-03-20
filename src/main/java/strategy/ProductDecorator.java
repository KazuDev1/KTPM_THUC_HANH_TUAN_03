package taxcalculation;

public abstract class ProductDecorator extends Product {
    protected Product product;

    public ProductDecorator(Product product) {
        super(product.getName(), product.getBasePrice());
        this.product = product;
    }

    @Override
    public double calculateFinalPrice() {
        return product.calculateFinalPrice();
    }
}
