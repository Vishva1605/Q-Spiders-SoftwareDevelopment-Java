package com.practice.projects.bag_ball_instanceof;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean exit = false;
        Bag b = new Bag();
        do{
            System.out.println("BAG & BALL");
            System.out.println("--------------------");
            System.out.println(" 1 | ADD BALL");
            System.out.println(" 2 | REMOVE BALL");
            System.out.println(" 3 | IS BAG EMPTY");
            System.out.println(" 4 | SHOW GAMES");
            System.out.println(" 5 | GET RADIUS");
            System.out.println(" 6 | SET RADIUS");
            System.out.println(" 7 | EXIT");
            System.out.println("--------------------");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1 -> {
                    if(!b.isBagEmpty()) {
                        System.out.println("Bag is Full");
                        break;
                    }
                    int n = menu();
                    sc.nextLine();
                    System.out.print("Enter the Radius : ");
                    double radius = sc.nextDouble();
                    sc.nextLine();
                    if(n==1){
                        b.addBall(new BasketBall(radius));
                        System.out.println("Basket Ball Added SuccessFully");
                    }else if(n==2){
                        b.addBall(new Tennis(radius));
                        System.out.println("Tennis Ball Added SuccessFully");
                    }else{
                        System.out.println("Invalid choice of Ball");
                    }
                }
                case 2 -> {
                    if(b.isBagEmpty()){
                        System.out.println("Cannot Remove Ball. Cuz Ball is Already Empty");
                    }else{
                        b.removeBall();
                    }
                }
                case 3 -> {
                    if(b.isBagEmpty()){
                        System.out.println("Yes Bag is Empty");
                    }else{
                        System.out.println("No Bag isn't Empty");
                    }
                }
                case 4 -> {
                    b.showGame();
                }
                case 5 -> {
                    System.out.println("Radius : " + b.bag.getRadius());
                }
                case 6 -> {
                    if (b.isBagEmpty()) {
                        System.out.println("Bag is Empty");
                    } else {
                        System.out.print("Enter New Radius : ");
                        double radius = sc.nextDouble();
                        b.bag.setRadius(radius);
                        System.out.println("Radius Updated Successfully");
                    }
                }
                case 7 -> {
                    exit = true;
                }
                default -> System.out.println("Invalid Choice! Try Again.");
            }
        }while(!exit);
        System.out.println("Thank You!");
    }
    public static int menu(){
        System.out.println("BALLS");
        System.out.println("---------------");
        System.out.println(" 1 | Basket Ball");
        System.out.println(" 2 | Tennis Ball");
        System.out.println("---------------");
        System.out.print("Enter Your Choice : ");
        return sc.nextInt();
    }
}
