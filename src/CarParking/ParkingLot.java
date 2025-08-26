package CarParking;

import java.util.List;

public class ParkingLot {
    public List<ParkingFloor> floors;

    public ParkingLot(List<ParkingFloor> floors) {
        this.floors = floors;
    }


    public Boolean parkVehicle(Vehicle vehicle){
        for(ParkingFloor floor  : floors){
            if(floor.parkVehicle(vehicle)){
                return true;
            }
        }
        return false;
    }

    public Boolean removeVehicle(Vehicle vehicle){
        for(ParkingFloor floor  : floors){
            if(floor.removeVehicle(vehicle)){
                return true;
            }
        }
        System.out.println("Car not found.");
        return false;
    }

    public void showAvailableSpots() {
        floors.forEach(ParkingFloor::showAvailableSpots);
    }

    public ParkingSpot assignSpot(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findSpotForVehicle(vehicle);
            if (spot != null && floor.parkVehicleAtSpot(spot, vehicle)) {
                return spot;
            }
        }
        return null;
    }

    public void releaseSpot(ParkingSpot spot,Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            if (floor.releaseSpot(spot,vehicle)) return;
        }
    }

}
