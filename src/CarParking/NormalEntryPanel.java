package CarParking;

public class NormalEntryPanel {
    private final ParkingLot lot;
    private final TicketManager ticketMgr;

    public NormalEntryPanel(ParkingLot lot, TicketManager tm) {
        this.lot = lot;
        this.ticketMgr = tm;
    }

    public ParkingTicket enter(Vehicle vehicle) {
        ParkingSpot spot = lot.assignSpot(vehicle);
        if (spot == null) {
            System.out.println("Lot Full!");
            return null;
        }
        return ticketMgr.issueTicket(vehicle, spot);
    }
}
