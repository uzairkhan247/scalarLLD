package CarParking;
import java.util.*;
public class TicketManager {

    private final Map<String, ParkingTicket> active = new HashMap<>();
    private int counter = 0;

    public ParkingTicket issueTicket(Vehicle vehicle, ParkingSpot spot) {
        String ticketId = "TCKT-" + (++counter);
        ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, spot);
        active.put(ticketId, ticket);
        System.out.println("Issued ticket " + ticketId);
        return ticket;
    }

    public ParkingTicket get(String ticketId) { return active.get(ticketId); }
    public void close(String ticketId) { active.remove(ticketId); }
}
