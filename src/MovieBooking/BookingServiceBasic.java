package MovieBooking;

import java.util.concurrent.locks.ReentrantLock;

public class BookingServiceBasic {
    private final PaymentProcessor paymentProcessor;
    private final NotificationService notificationService;
    private final ReentrantLock lock = new ReentrantLock(true); // fair lock

    public BookingServiceBasic(PaymentProcessor paymentProcessor, NotificationService notificationService) {
        this.paymentProcessor = paymentProcessor;
        this.notificationService = notificationService;
    }

    public boolean  book(User user,Show show,Seat seat,double price){
        boolean acquired = false;
        try {
            acquired = lock.tryLock(50, java.util.concurrent.TimeUnit.MILLISECONDS);
            if (!acquired) {
                System.out.println(Thread.currentThread().getName() + " could not acquire lock for seat " + seat.number);
                return false;
            }
            System.out.println(Thread.currentThread().getName()
                    + " attempting to book seat " + seat.number + " for user " + user.name);
            if(seat.booked){
                System.out.println(Thread.currentThread().getName()
                        + " FAILED: seat " + seat.number
                        + " already booked—another user got it!");
                return false;
            }
            // Simulate delay to amplify the race window
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            paymentProcessor.pay(user, price);
            seat.booked = true;
            System.out.println(Thread.currentThread().getName()
                    + " SUCCESS — seat " + seat.number + " booked for user " + user.name);
            notificationService.notify(user, "Booking confirmed for " + seat.number);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } finally {
            if (acquired) lock.unlock();
        }
    }
}
