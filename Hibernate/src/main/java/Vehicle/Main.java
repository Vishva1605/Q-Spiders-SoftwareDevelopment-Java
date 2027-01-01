package Vehicle;

import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("WELCOME TO VEHICLE MINI PROJECT USING HIBERNATE");
        System.out.println("------------------------------------------------------\n");
        boolean isIn = true;
        VehicleDAO vehicle = new VehicleImpl();
        do{
            System.out.println("\nOPERATIONS YOU CAN DO\n------------------------------------------------------\n1 | ADD NEW VEHICLE DETAILS\n2 | DISPLAY ALL VEHICLES\n3 | SEARCH VEHICLE BY ID\n4 | UPDATE VEHICLE DETAILS USING VEHICLE ID\n5 | DELETE A VEHICLE BY ID\n6 | SEARCH VEHICLES BY NAME\n7 | FIND VEHICLES BASED ON PRICE RANGE\n8 | DISPLAY VEHICLES IN ASCENDING ORDER OF PRICE\n9 | FIND VEHICLES MANUFACTURED AFTER A GIVEN YEAR\n10 | COUNT THE TOTAL NUMBER OF VEHICLES\n11 | EXIT\n------------------------------------------------------\n");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();sc.nextLine();
            switch (choice){
                case 1 -> {
                    Vehicle v = new Vehicle(getId(),getName(),getBrand(),getModel(),getFuelType(),getPrice(),getColor(),getManufacturingYear());
                    vehicle.addNewVehicleDetails(v);
                }
                case 2 -> {
                    List<Vehicle> list = vehicle.displayAllVehicles();
                    if(list.isEmpty()){
                        System.out.println("List is Empty");
                    }else{
                        for(Vehicle v : list){
                            System.out.println(v);
                        }
                    }
                }
                case 3 -> {
                    Vehicle v = vehicle.searchVehicleById(getId());
                    if(v!=null){
                        System.out.println(v);
                    }else{
                        System.out.println("Id Not Found");
                    }
                }
                case 4 -> {
                    vehicle.updateVehicleDetailsUsingVehicleId(getId());
                }
                case 5 -> {
                    vehicle.deleteAVechicleById(getId());
                }
                case 6 -> {
                    List<Vehicle> list = vehicle.searchVehiclesByName(getName());
                    if(list.isEmpty()){
                        System.out.println("List is Empty");
                    }else{
                        for(Vehicle v : list){
                            System.out.println(v);
                        }
                    }
                }
                case 7 ->{
                    System.out.print("Enter your Price (FROM) : ");
                    double from = sc.nextDouble();
                    System.out.print("Enter your Price (To) : ");
                    double to = sc.nextDouble();
                    sc.nextLine();
                    List<Vehicle> list = vehicle.findVehiclesBasedOnPriceRange(from,to);
                    if(list.isEmpty()){
                        System.out.println("List is Empty");
                    }else{
                        for(Vehicle v : list){
                            System.out.println(v);
                        }
                    }
                }
                case 8 -> {
                    List<Vehicle> list = vehicle.displayVehiclesInAscendingOrderOfPrice();
                    if(list.isEmpty()){
                        System.out.println("List is Empty");
                    }else{
                        for(Vehicle v : list){
                            System.out.println(v);
                        }
                    }
                }
                case 9 -> {
                    List<Vehicle> list = vehicle.findVehiclesManufacturedAfterAGivenYear(getManufacturingYear());
                    if(list.isEmpty()){
                        System.out.println("List is Empty");
                    }else{
                        for(Vehicle v : list){
                            System.out.println(v);
                        }
                    }
                }
                case 10 -> {
                    System.out.println("Total : "+vehicle.countTheTotalNumberOfVehicles());
                }
                case 11 -> {
                    isIn = false;
                    System.out.println("Thank You!");
                }
                default -> System.out.println("Invalid Choice");
            }
        }while(isIn);
    }
    static int getId(){
        System.out.print("Enter your VehicleId : ");
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }
    static String getName(){
        System.out.print("Enter your VehicleName : ");
        return sc.nextLine();
    }
    static String getBrand(){
        System.out.print("Enter your VehicleBrand : ");
        return sc.nextLine();
    }
    static String getModel(){
        System.out.print("Enter your VehicleModel : ");
        return sc.nextLine();
    }
    static String getFuelType(){
        System.out.print("Enter your VehicleFuelType : ");
        return sc.nextLine();
    }
    static double getPrice(){
        System.out.print("Enter your VehiclePrice : ");
        double price = sc.nextDouble();
        sc.nextLine();
        return price;
    }
    static String getColor(){
        System.out.print("Enter your VehicleColor : ");
        return sc.nextLine();
    }
    static int getManufacturingYear(){
        System.out.print("Enter your VehicleManufacturingYear : ");
        int year = sc.nextInt();
        sc.nextLine();
        return year;
    }
}
