package CarParking;

public class CardPayment implements PaymentStrategy {
    @Override public void pay(double amount) {
        System.out.println("Processing card payment: $" + amount);
    }
}
