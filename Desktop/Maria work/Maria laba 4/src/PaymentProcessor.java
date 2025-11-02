// до рефакторингу 

/* 
public class PaymentProcessor {
    private CreditCardPayment creditCardPayment;
    private PayPalPayment payPalPayment;

    public PaymentProcessor() {
        this.creditCardPayment = new CreditCardPayment();
        this.payPalPayment = new PayPalPayment();
    }

    public void processPayment(String method, double amount) {
        System.out.println("\n=== PaymentProcessor: Starting processing for " + method + " ===");
        switch (method) {
            case "CreditCard" -> creditCardPayment.pay(amount);
            case "PayPal" -> payPalPayment.pay(amount);
            default -> System.out.println("ERROR: Unknown payment method: " + method);
        }
        System.out.println("================================================================");
    }
}
*/

//після рефакторингу
public class PaymentProcessor {
    private Payable payment;

    // Тепер залежимо від інтерфейсу, не від конкретних класів
    public PaymentProcessor(Payable payment) {
        this.payment = payment;
    }

    public void process(double amount) {
        System.out.println("\n=== PaymentProcessor: Processing payment ===");
        payment.pay(amount);
        System.out.println("============================================");
    }
}