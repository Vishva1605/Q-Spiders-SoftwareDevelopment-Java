package com.practice.projects.library;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean exit = false;
        do{
            System.out.println("STUDENT BAG MANAGEMENT");
            System.out.println("--------------------------------------");
            System.out.println("1 | ADD BOOK");
            System.out.println("2 | REMOVE BOOK");
            System.out.println("3 | NUMBER OF BOOKS PRESENT IN BAG");
            System.out.println("4 | DETAILS OF BOOKS IN BAG");
            System.out.println("5 | DETAILS OF BAG");
            System.out.println("6 | EXIT");
            System.out.println("--------------------------------------");
            System.out.print("ENTER YOUR CHOICE : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1 -> {
                    System.out.print("Enter Book Name      : ");
                    String name = sc.nextLine();
                    System.out.print("Enter Book Price     : ");
                    int price = sc.nextInt();sc.nextLine();
                    System.out.print("Enter Author Of Book : ");
                    String author = sc.nextLine();
                    Book b = new Book(name,price,author);
                    Bag.addBook(b);
                }
                case 2 -> Bag.removeBook();
                case 3 -> System.out.println("Books Present in Bag : "+Bag.i);
                case 4 -> Bag.detailsOfBookInBag();
                case 5 -> Bag.detailsOfBag();
                case 6 -> exit = true;
                default -> System.out.println("Invalid Choice Try Again");
            }
        }while(!exit);
        System.out.println("Thank You!");
    }
}
