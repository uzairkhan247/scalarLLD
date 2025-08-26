package MovieBooking;

public class DummyPaymentProcessor implements PaymentProcessor{
    public boolean pay(User user, double amount) {
        return true;
    }
}
