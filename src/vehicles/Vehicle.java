package vehicles;

abstract public class Vehicle {
    private int vehicleID;
    private int ownerID;
    private int year;
    private String model;
    private String country;

     public Vehicle(int vehicleID, int ownerID, int year, String model, String country){
        this.vehicleID = vehicleID;
        this.ownerID = ownerID;
        this.year = year;
        this.model = model;
        this.country = country;
        }

// setters
    public void setYear(int year){
        this.year = year;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setCountry(String country){
        this.country = country;
    }

    public void setOwnerID(int ownerID){
        this.ownerID = ownerID;
    }
    public void setVehicleID(int vehicleID){
        this.vehicleID = vehicleID;
    }

// getters
    public int getYear(){
        return year;
    }
    public String getModel(){
      return model;
   }
    public String getCountry(){
        return country;
    }
    public int getOwnerID(){
        return ownerID;
    }
    public int getVehicleID(){
        return vehicleID;
    }

    abstract public void displayInfo();
}
