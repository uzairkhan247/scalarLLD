package MovieBooking;

public class ConsoleNotificationService implements NotificationService {
    @Override
    public void notify(User user, String message) {
        System.out.println("Notify to " + user.name + ": " + message);
    }
}
