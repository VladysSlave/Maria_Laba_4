public class CreditCardPayment implements Payable {
    public void process() {
        System.out.printf("~~~ Credit Card Payment Processing ~~~%n");
    }

    @Override
    public void pay(double amount) {
        System.out.printf("~~~ Credit Card Payment of %.2f ~~~%n", amount);
    }
}
