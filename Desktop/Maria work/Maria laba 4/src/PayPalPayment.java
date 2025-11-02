public class PayPalPayment implements Payable {
    @Override
    public void pay(double amount) {
        System.out.printf("PayPal Payment of %.2f%n", amount);
    }
}
