package vehicles;

public class Motorcycle extends Vehicle{
    private int engineCapacity;
    private int wheelsNum;

    public Motorcycle(int vehicleID, int ownerID, int year, String model, String country, int engineCapacity, int wheelsNum) {
        super(vehicleID, ownerID, year, model, country);
        this.engineCapacity = engineCapacity;
        this.wheelsNum = wheelsNum;
    }

    public void setEngineCapacity(int engineCapacity){
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity(){
        return engineCapacity;
    }

    public void displayInfo(){
    System.out.println( "***** Motorcycle Informations *****\n\nYear: " + getYear() + 
    "\nVehicle ID: " + getVehicleID() +
    "\nOwner ID: " + getOwnerID() +
    "\nModel: " + getModel() + 
    "\nCountry: " + getCountry() + 
    "\nEngine Capacity: " + engineCapacity +
    "\nWheels Number: " + wheelsNum +
    "\n-------------------------------\n\n");
    }
}
