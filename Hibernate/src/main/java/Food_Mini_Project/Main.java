package Food_Mini_Project;

import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean isIn = true;
        System.out.println("WELCOME TO FOOD PROJECT");
        System.out.println("---------------------------------------------------");
        do{
            System.out.println("\n\tOPERATIONS");
            System.out.println("------------------------------------------------------");
            System.out.println("1  | DISPLAY ALL RECORDS");
            System.out.println("2  | DISPLAY ONLY FOOD NAME");
            System.out.println("3  | DISPLAY FOODS IN VEG");
            System.out.println("4  | DISPLAY FOODS GREATER THAN 200.Rs");
            System.out.println("5  | DISPLAY FOODS CURRENTLY AVAILABLE");
            System.out.println("6  | DISPLAY FOODS CONTAINS QUANTITY LESS THAN 10");
            System.out.println("7  | DISPLAY FOODS OVER 4.0 STAR RATING");
            System.out.println("8  | DISPLAY FOODS BY RESTAURANT");
            System.out.println("9  | DISPLAY FOODS BETWEEN 100.Rs AND 300.Rs");
            System.out.println("10 | EXIT");
            System.out.println("------------------------------------------------------\n");
            System.out.print("Enter your Choice : ");
            int choice = sc.nextInt();
            FoodDAO food = new FoodDAOImpl();
            switch (choice){
                case 1 -> {
                    List<Foodie> list = food.displayAllRecords();
                    if(list.isEmpty()){
                        System.out.println("FOOD DB IS EMPTY");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 2 ->{
                    List<String> list = food.displayOnlyFoodNames();
                    if(list.isEmpty()){
                        System.out.println("FOOD DB IS EMPTY");
                    }else{
                        for(String s : list){
                            System.out.println(s);
                        }
                    }
                }
                case 3 ->{
                    List<Foodie> list = food.displayVegFoods();
                    if (list.isEmpty()){
                        System.out.println("NO VEG ITEMS AVAILABLE");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 4 -> {
                    List<Foodie> list = food.displayFoodsGreaterThan200();
                    if(list.isEmpty()){
                        System.out.println("NO ITEMS FOUND OVER 200.Rs");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 5 -> {
                    List<Foodie> list = food.displayFoodsCurrentlyAvailable();
                    if(list.isEmpty()){
                        System.out.println("NO ITEMS CURRENTLY AVAILABLE");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 6 -> {
                    List<Foodie> list = food.displayFoodsQuantityLessThan10();
                    if(list.isEmpty()){
                        System.out.println("No FOODS HAVE QUANTITY LESS THAN 10");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 7 -> {
                    List<Foodie> list = food.displayFoodsRatingOver4();
                    if(list.isEmpty()){
                        System.out.println("NO ITEMS AVAILABLE OVER RATING 4.0");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 8 -> {
                    sc.nextLine();
                    System.out.print("Enter the Restaurant Name : ");
                    String restaurantName = sc.nextLine();
                    List<Foodie> list = food.displayFoodByRestaurant(restaurantName);
                    if (list.isEmpty()){
                        System.out.println("NO ITEMS AVAILABLE");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 9 -> {
                    List<Foodie> list = food.displayFoodsBetween100And300();
                    if(list.isEmpty()){
                        System.out.println("NO FOODS AVAILABLE AT THE PRICE RANGE BETWEEN 100 & 300");
                    }else{
                        for(Foodie f : list){
                            System.out.println(f);
                        }
                    }
                }
                case 10 -> {
                    isIn = false;
                    System.out.println("Thanking You!");
                }
                default -> System.out.println("INVALID INPUT. TRY AGAIN");
            }
        }while (isIn);
    }
}
