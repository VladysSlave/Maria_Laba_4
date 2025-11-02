public class BitcoinPayment implements Payable {
    @Override
    public void pay(double amount) {
        System.out.printf("Bitcoin Payment of %.2f%n", amount);
    }
}
