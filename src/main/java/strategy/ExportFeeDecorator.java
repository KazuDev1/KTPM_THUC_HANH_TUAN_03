package taxcalculation;

public class ExportFeeDecorator extends ProductDecorator {
    private static final double EXPORT_FEE = 50.0;

    public ExportFeeDecorator(Product product) {
        super(product);
    }

    @Override
    public double calculateFinalPrice() {
        return super.calculateFinalPrice() + EXPORT_FEE;
    }
}
