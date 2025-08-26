package CarParking;

public class ExitPanel {
    private final FareCalculator fareCalc = new FareCalculator();
    private final TicketManager ticketMgr;
    private final ParkingLot parkingLot;

    public ExitPanel(TicketManager tMgr, ParkingLot lot) {
        this.ticketMgr = tMgr;
        this.parkingLot = lot;
    }

    public void exit(String ticketId, PaymentStrategy paymentMethod) {
        ParkingTicket ticket = ticketMgr.get(ticketId);
        if (ticket == null) {
            System.out.println("Invalid ticket!");
            return;
        }

        double fare = fareCalc.calculateFare(ticket);
        paymentMethod.pay(fare);
        parkingLot.releaseSpot(ticket.getSpot(),ticket.getVehicle());
        ticketMgr.close(ticketId);
        System.out.println("Exit process complete for ticket " + ticketId);
    }
}
