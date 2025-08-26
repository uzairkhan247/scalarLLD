package CarParking;

import java.util.List;

public class ParkingFloor {
    private final String floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(String floorNumber,List<ParkingSpot> spots){
        this.floorNumber = floorNumber;
        this.spots = spots;
    }

    public Boolean parkVehicle(Vehicle vehicle){
        for(ParkingSpot spot : spots){
            if(spot.addVehicle(vehicle)){
                System.out.println("Parked " + vehicle.getLicensePlate() +
                        " at spot " + spot.getId());
                return true;
            }
        }
        System.out.println("No available spots.");
        return false;
    }

    public Boolean removeVehicle(Vehicle vehicle){
        for(ParkingSpot spot : spots){
            if(vehicle.getLicensePlate().equals(spot.getCurrentvehicle().getLicensePlate())){
                spot.removeVehicle(vehicle);
                System.out.println("Removed " + vehicle.getLicensePlate() +
                        " from spot " + spot.getId());
                return true;
            }
        }
        System.out.println("Car not found.");
        return false;
    }

    public void showAvailableSpots() {
        spots.stream()
                .filter(ParkingSpot::isFree)
                .forEach(s -> System.out.println("Spot " + s.getId() + " free on floor " + floorNumber));
    }

    public ParkingSpot findSpotForVehicle(Vehicle vehicle) {
        for (ParkingSpot spot : spots) {
            if (spot.canFitVehicle(vehicle)) {
                return spot;
            }
        }
        return null;
    }

    public boolean parkVehicleAtSpot(ParkingSpot spot, Vehicle vehicle) {
        if (spot.addVehicle(vehicle)) {
            //displayBoard.update(spot.getSize(), -1);
            System.out.println("Parked " + vehicle.getLicensePlate() +
                    " at spot " + spot.getId() + " on floor " + floorNumber);
            return true;
        }
        return false;
    }

    /** Frees the spot and updates display. */
    public boolean releaseSpot(ParkingSpot spot,Vehicle vehicle) {
        if (spot.removeVehicle(vehicle)) {
            //displayBoard.update(spot.getSize(), 1);
            System.out.println("Released spot " + spot.getId() + " on floor " + floorNumber);
            return true;
        }
        return false;
    }


}
