package CarParking;

public abstract class Vehicle {

    private final String licensePlate;

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleSize getSize() {
        return size;
    }

    protected  final VehicleSize size;

    public Vehicle(String licensePlate,VehicleSize size){
        this.licensePlate = licensePlate;
        this.size = size;
    }
    public abstract boolean canFitInSpot(ParkingSpot sopt);

}
