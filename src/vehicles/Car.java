package vehicles;

public class Car extends Vehicle{
  private int seatsNum;
 

    public Car(int vehicleID, int ownerID, int year, String model, String country, int seatsNum) {
      super(vehicleID, ownerID, year, model, country);
      this.seatsNum = seatsNum;}


    public void setSeatsNum(int seatsNum){
        this.seatsNum = seatsNum;
    }
    public int getSeatsNum(){
        return seatsNum;
    }

     public void displayInfo(){
        System.out.println( "***** Car Informations *****\n\nYear: " + getYear() + 
        "\nVehicle ID: " + getVehicleID() +
        "\nOwner ID: " + getOwnerID() +
        "\nModel: " + getModel() + 
        "\nCountry: " + getCountry() + 
        "\nSeats Number: " + seatsNum +
        "\n-------------------------------\n\n");
      }
  
}
