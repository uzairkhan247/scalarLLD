package CarParking;

public class FareCalculator {
    private static final double RATE_PER_HOUR=5;
    public double calculateFare(ParkingTicket ticket){
        long now = System.currentTimeMillis();
        long hours = (now - ticket.getEntryTimestamp())/(1000 * 60 * 60) + 1;
        return hours*RATE_PER_HOUR;
    }
}
