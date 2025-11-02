// до рефакторингу

/* 
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing Strong Dependency (Tight Coupling) ===");
        PaymentProcessor processor = new PaymentProcessor();

        processor.processPayment("CreditCard", 150.00);
        processor.processPayment("PayPal", 49.99);
    }
}
*/

// після рефакторингу

public class Main {
    public static void main(String[] args) {
        System.out.println("DIP + OCP demonstration:");

        PaymentProcessor creditCardProcessor = new PaymentProcessor(new CreditCardPayment());
        creditCardProcessor.process(150.0);

        PaymentProcessor paypalProcessor = new PaymentProcessor(new PayPalPayment());
        paypalProcessor.process(49.99);

        PaymentProcessor bitcoinProcessor = new PaymentProcessor(new BitcoinPayment());
        bitcoinProcessor.process(300.0);
    }
}
