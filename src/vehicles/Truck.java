package vehicles;

public class Truck extends Vehicle{
 
    private double loadingCapacity; // in tons

    public Truck( int vehicleID, int ownerID, int year, String model, String country, double loadingCapacity) {
    super(vehicleID, ownerID, year, model, country);
    this.loadingCapacity = loadingCapacity;}

    public void setLoadingCapacity(double loadingCapacity) {
    this.loadingCapacity = loadingCapacity;}

    public double getLoadingCapacity() {
    return loadingCapacity;}

    public void displayInfo(){
    System.out.println( "***** Truck Informations *****\n\nYear: " + getYear() + 
    "\nVehicle ID: " + getVehicleID() +
    "\nOwner ID: " + getOwnerID() +
    "\nModel: " + getModel() + 
    "\nCountry: " + getCountry() + 
    "\nLoading Capacity: " + loadingCapacity + 
    "\n-------------------------------\n\n");
    }
 }
