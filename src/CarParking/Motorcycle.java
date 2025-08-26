package CarParking;

public class Motorcycle extends Vehicle{

    public Motorcycle(String plate){
        super(plate,VehicleSize.MOTORCYCLE);
    }
    @Override
    public boolean canFitInSpot(ParkingSpot spot){
        return true;
    }
}
