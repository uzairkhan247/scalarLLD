package CarParking;

public class Car extends Vehicle{

    public Car(String plate){
        super(plate,VehicleSize.COMPACT);
    }
    @Override
    public boolean canFitInSpot(ParkingSpot spot){
        return spot.getSize() == VehicleSize.COMPACT || spot.getSize() == VehicleSize.LARGE;
    }
}
//comments
/*
1. Single Responsibility: each subclass only knows its fitting rules.
2. Open for extension: easy to add new types (e.g. Truck) without modifying existing code.
*/
