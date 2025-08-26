package CarParking;

public class  ParkingSpot {
    private final String Id;
    private final VehicleSize size;
    private Vehicle currentvehicle;

    public Vehicle getCurrentvehicle() {
        return currentvehicle;
    }

    public ParkingSpot(String Id, VehicleSize size){
        this.Id = Id;
        this.size = size;
    }

    public String getId() {
        return Id;
    }

    public VehicleSize getSize() {
        return size;
    }

    public boolean isFree(){
        return currentvehicle == null;
    }

    public boolean canFitVehicle(Vehicle vehicle){
        return isFree() && vehicle.canFitInSpot(this);
    }

   public boolean addVehicle(Vehicle vehicle) {
       if (!canFitVehicle(vehicle)) return false;
       this.currentvehicle = vehicle;
       return true;
   }

   public boolean removeVehicle(Vehicle vehicle) {
       if(isFree())return false;
       this.currentvehicle = null;
       return true;
   }

}
/*
Encapsulation: handles its own state and logic for parking/leaving.
SRP: single purpose of managing spot state and fit checks.
 */

