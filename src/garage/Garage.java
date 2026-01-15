package garage;

public class Garage {
    private vehicles.Vehicle[] allVehicles;
    private int count;
    // private ArrayList<vehicles.Vehicle> allVehicles  = new ArrayList<>();

public Garage(){
  allVehicles = new vehicles.Vehicle[100];
  count = 0;
}

// print all vehicles    
public void printAll(){
    if (count == 0) {
      System.out.println("No vehicles in the garage.\n");
    } else {  System.out.println("--------------------\n\n***** All Vehicles in Garage *****\n");
    for(int i=0; i<count; i++){
       allVehicles[i].displayInfo();}
    }
  }

// print vehicles by owner ID
  public void printOwnersVehicles(int ownerID){
    boolean found = false;
    for (int i=0; i<count; i++){
     if (allVehicles[i].getOwnerID() == ownerID) {
        allVehicles[i].displayInfo();
        found = true;
     } 
    }
    if (!found){
      System.out.println("No vehicles found for owner ID: " + ownerID + "\n");
    }
  }

// add existing object
  public void addVehicle(vehicles.Vehicle vehicle){ 
    if (count < allVehicles.length) {
      allVehicles[count] = vehicle;
      count++;
    }
    else {
      System.out.println("Garage is full, cannot add more vehicles.");
    }
   }

// add Truck by parameters
  public void addVehicle(int vehicleID, int ownerID, int year, String model, String country, double weight){
    if (count < allVehicles.length) {
      vehicles.Truck newTruck = new vehicles.Truck(vehicleID, ownerID, year, model, country, weight);
      allVehicles[count] = newTruck;
      count++;
    }
    else {
      System.out.println("Garage is full, cannot add more vehicles.");
    }
  }

// add Car by parameters
   public void addVehicle(int vehicleID, int ownerID, int year, String model, String country, int seatsNum){
    if (count < allVehicles.length) {
      vehicles.Car newCar = new vehicles.Car(vehicleID, ownerID, year, model, country, seatsNum);
      allVehicles[count] = newCar;
      count++;
    }
    else {
      System.out.println("Garage is full, cannot add more vehicles.");
    }
  }

// add Motorcycle by parameters
   public void addVehicle(int vehicleID, int ownerID, int year, String model, String country, int engineCapacity, int wheelsNum){
    if (count < allVehicles.length) {
      vehicles.Motorcycle newMotorcycle = new vehicles.Motorcycle(vehicleID, ownerID, year, model, country, engineCapacity, wheelsNum);
      allVehicles[count] = newMotorcycle;
      count++;
    }
    else {
      System.out.println("Garage is full, cannot add more vehicles.");
    }
  }

// delete vehicle by year
public boolean deleteVehicle(int year){
    for(int i=0; i<count; i++){
        if (allVehicles[i].getYear() == year){
          allVehicles[i] = allVehicles[count - 1];
          allVehicles[count -1] = null;
          count--;
          i --;
          return true;
        } 
    }
    return false;
  }

// delete vehicle by country
  public boolean deleteVehicle(String country){
    for(int i=0; i<count; i++){
        if (allVehicles[i].getCountry().equalsIgnoreCase(country)){
          allVehicles[i] = allVehicles[count - 1];
          allVehicles[count -1] = null;
          count--;
          i--;
          return true;
        }   
    }
    return false;
  }

// delete vehicle by model  
  public boolean deleteVehicleModel(String model){
    for(int i=0; i<count; i++){
        if (allVehicles[i].getModel().equalsIgnoreCase(model)){
          allVehicles[i] = allVehicles[count - 1];
          allVehicles[count -1] = null;
          count--;
          i--;
        return true;
        }
    }
   return false;
  }

// update vehicle owner
   public boolean updateVehicleOwner(int vehicleID, int currentOwnerID, int newOwnerID){
    for(int i = 0; i <count; i++){
      if ((allVehicles[i].getVehicleID() == vehicleID)
         && 
        (allVehicles[i].getOwnerID() == currentOwnerID)){
          allVehicles[i].setOwnerID(newOwnerID);
          return true;
         
      }
    }
    return false;
  }

}