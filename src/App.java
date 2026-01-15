import garage.Garage;
import java.util.Scanner;


public class App {
    public static void main(String[] args) {
    Garage garage = new Garage();
    Scanner scanner = new Scanner(System.in);
    int choice = 0;

    do { 
        System.out.println("******* Menu *******");
        System.out.println("1. Add a vehicle");
        System.out.println("2. Update a vehicle:");
        System.out.println("3. remove a vehicle:");
        System.out.println("4. Display vehicles:");
        System.out.println("5. Display details of a vehicle:");
        System.out.println("0. Exit\n");

        System.out.print("Enter your choice: ");
        choice = Integer.parseInt(scanner.nextLine());
        clearScreen();

    switch (choice){
        case 1: // Add a vehicle
            System.out.println("Choose the vehicle type: ");
            System.out.println("1. Car");
            System.out.println("2. Motorcycle");
            System.out.println("3. Truck\n");

            System.out.print("Enter your choice: ");
            int vehicleType = Integer.parseInt(scanner.nextLine());
            clearScreen();

            switch(vehicleType){ 
                case 1:  // Create a new Car object and add it to the garage
                    System.out.println("Enter car's ID: ");
                    int carId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter owner's ID: ");
                    int carOwnerId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter car's year: ");
                    int carYear = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter car's model: ");
                    String carModel = scanner.nextLine();
                    System.out.println("Enter car's country: ");
                    String carCountry = scanner.nextLine();
                    System.out.println("Enter number of seats: ");
                    int seatsNum = Integer.parseInt(scanner.nextLine());
                   loadingScreen();
                    

                    garage.addVehicle(carId, carOwnerId, carYear, carModel, carCountry, seatsNum);
                    System.out.println("Car added successfully!\n");
                    pause(1500);
                    clearScreen();

                    break;

                case 2: // Create a new Motorcycle object and add it to the garage
                    System.out.println("Enter Motorcycle's ID: ");
                    int motorId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter owner's ID: ");
                    int motorOwnerId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Motorcycle's year: ");
                    int motorYear = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Motorcycle's model: ");
                    String model = scanner.nextLine();
                    System.out.println("Enter Motorcycle's country: ");
                    String motorCountry = scanner.nextLine();
                    System.out.println("Enter engine capacity: ");
                    int engineCapacity = Integer.parseInt(scanner.nextLine());
                   loadingScreen();
                    
                    garage.addVehicle(motorId, motorOwnerId, motorYear, model, motorCountry, engineCapacity);
                    System.out.println("Motorcycle added successfully!\n");
                    pause(1500);
                    clearScreen();
                    break;

                case 3: // Create a new Truck object and add it to the garage
                    System.out.println("Enter Truck's ID: ");
                    int truckId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter owner's ID: ");
                    int truckOwnerId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Truck's year: ");
                    int truckYear = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Truck's model: ");
                    String truckModel = scanner.nextLine();
                    System.out.println("Enter Truck's country: ");
                    String truckCountry = scanner.nextLine();
                    System.out.println("Enter loading capacity: ");
                    double loadingCapacity = Double.parseDouble(scanner.nextLine());
                    loadingScreen();

                    garage.addVehicle(truckId, truckOwnerId, truckYear, truckModel, truckCountry, loadingCapacity);
                    System.out.println("Truck added successfully!\n");
                    pause(1500);
                    clearScreen();
                    break;
                default:
                    loadingScreen();
                    System.out.println("Invalid vehicle type!\n");
                    pause(1500);
                    clearScreen();
                    break;
                 }
            break;

        case 2: // update a vehicle ownerID
            System.out.println("Enter vehicle ID to update: ");
            int vehicleID = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter current owner ID: ");
            int currentOwnerID = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter new owner ID: ");
            int newOwnerID = Integer.parseInt(scanner.nextLine());
            loadingScreen();
            boolean updated = garage.updateVehicleOwner(vehicleID, currentOwnerID, newOwnerID);
            if (updated){
                System.out.println("Vehicle owner updated successfully.\n");
                pause(1500);
                clearScreen();
            } else {
                System.out.println("No vehicle found with the given vehicleID and ownerID.\n");
                pause(1700);
                clearScreen();
            }
            break;

        case 3: // remove a vehicle
            System.out.println("Delete vehicle by: ");
            System.out.println("1. Year");
            System.out.println("2. Country");
            System.out.println("3. Model\n");

            System.out.print("Enter your choice: ");
            int deleteChoice = Integer.parseInt(scanner.nextLine());
            clearScreen();

            switch(deleteChoice){
                case 1: // delete by year
                    System.out.println("Enter year to delete vehicles: ");
                    int year = Integer.parseInt(scanner.nextLine());
                    loadingScreen();
                    boolean deleted = garage.deleteVehicle(year);
                    if (deleted){
                        System.out.println("Vehicle(s) with year " + year + " has been deleted.\n");
                        pause(1500);
                        clearScreen();
                    } else {
                        System.out.println("No vehicle found with the year " + year + ".\n");
                        pause(1500);
                        clearScreen();
                    }
                    break;

                case 2: // delete by country
                    System.out.println("Enter country to delete vehicles: ");
                    String country = scanner.nextLine();
                    loadingScreen();
                    boolean isDeleted = garage.deleteVehicle(country);
                    if (isDeleted){
                        System.out.println("Vehicle(s) with country " + country + " has been deleted.\n");
                        pause(1500);
                        clearScreen();
                    } else {
                        System.out.println("No vehicle found with the country " + country + ".\n");
                        pause(1500);
                        clearScreen();
                    }
                    break;

                case 3:// delete by model
                    System.out.println("Enter model to delete vehicles: ");
                    String model = scanner.nextLine();
                    loadingScreen();
                    boolean modelDeleted = garage.deleteVehicleModel(model);
                    if (modelDeleted){
                        System.out.println("Vehicle(s) with model " + model + " has been deleted.\n");
                        pause(1500);
                        clearScreen();
                    } else {
                        System.out.println("No vehicle found with the model " + model + ".\n");
                        pause(1500);
                        clearScreen();
                    }
                    break;
                default:
                    System.out.println("Invalid choice!\n");
                    pause(1500);
                    clearScreen();
                    break;
            }
            break;

        case 4: // Display all vehicles
            garage.printAll();
            System.out.println("Press Enter to return to the menu...");
            scanner.nextLine();
            clearScreen();
            break;
           
      
        case 5:// Display vehicles by owner ID
            System.out.println("Enter owner ID to display their vehicles: ");
            int ownerID = Integer.parseInt(scanner.nextLine());
            loadingScreen();
            garage.printOwnersVehicles(ownerID);
            System.out.println("Press Enter to return to the menu...");
            scanner.nextLine();
            clearScreen();
            break;
        default:
            System.out.println("Invalid choice!\n");
            pause(2300);
            clearScreen();
        case 0:
        loadingScreen();
        System.out.println("Exiting the program. Goodbye!");
        pause(1000);
        break;    
    } 

   
    } while (choice != 0);
    }
// Method to clear the console screen
public static void clearScreen() {
    try {
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            new ProcessBuilder("bash", "-c", "clear").inheritIO().start().waitFor();
        }

    } catch (Exception e) {
        for (int i = 0; i < 50; i++) System.out.println();
    }
  }

public static void pause(int millis){
    try {
        Thread.sleep(millis);
    } catch (Exception e) {
        Thread.currentThread().interrupt();
    }
}

  public static void loading(){
    try {
        for (int i = 0; i < 3; i++) {
            System.out.print(".");
            Thread.sleep(500);
        }
        System.out.println();
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
  }
  public static void loadingScreen(){
    clearScreen();
    loading();
    clearScreen();
  }
}
