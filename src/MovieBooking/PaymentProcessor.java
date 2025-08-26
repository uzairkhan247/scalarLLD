package MovieBooking;

public interface PaymentProcessor {
    boolean pay(User user, double amount);
}
