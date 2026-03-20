import ordermanagement.*;
import taxcalculation.*;
import paymentsystem.*;

public class MainApp {
    public static void main(String[] args) {
        // --- 1. Order Management System ---
        System.out.println("--- Scenario 1: Order Management System ---");
        Order order = new Order(500.0);
        System.out.println("Initial: " + order.getStatusInfo());

        // Strategy for shipping
        order.setShippingStrategy(new FastShipping());
        System.out.println("Total price with shipping: " + order.calculateTotalCost());

        // Decorator for Gift wrap
        Order decoratedOrder = new GiftWrapDecorator(order);
        System.out.println("Total price with shipping + gift wrap: " + decoratedOrder.getTotalPrice());

        // State Transitions
        decoratedOrder.process();
        System.out.println(decoratedOrder.getStatusInfo());
        decoratedOrder.deliver();
        System.out.println(decoratedOrder.getStatusInfo());

        // --- 2. Tax Calculation ---
        System.out.println("\n--- Scenario 2: Tax Calculation ---");
        Product product = new Product("Laptop", 1000.0);

        // Strategy for different taxes
        product.setTaxStrategy(new SpecialTaxStrategy());
        System.out.println("Product Price (Luxury): " + product.calculateFinalPrice());

        // State for recording tax process
        ProductContext pc = new ProductContext(product);
        System.out.println("State: " + pc.getStatus());
        pc.applyTax();
        System.out.println("State after applied: " + pc.getStatus());

        // Decorator for Export Fee
        Product exportedProduct = new ExportFeeDecorator(product);
        System.out.println("Final cost with export fee: " + exportedProduct.calculateFinalPrice());

        // --- 3. Payment System ---
        System.out.println("\n--- Scenario 3: Payment System ---");
        PaymentStrategy basicPayment = new CreditCardPayment();

        // Decorator for extra features: Processing fee
        PaymentStrategy decoratedPayment = new FeeDecorator(basicPayment, 5.0);
        decoratedPayment.pay(200.0);

        // State managing payment lifecycle
        PaymentContext payContext = new PaymentContext();
        System.out.println("Payment state: " + payContext.getCurrentStatus());
        payContext.processPayment();
        System.out.println("Payment state after process: " + payContext.getCurrentStatus());
    }
}
