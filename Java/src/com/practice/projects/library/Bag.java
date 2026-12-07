package com.practice.projects.library;

public class Bag {
    static Book[] book = new Book[4];
    static int i = 0;
    static String brand = "Wild Craft";
    static int price = 3000;
    static String color = "Grey";
    public static void addBook(Book b){
        if(!isBookAddable()){
            System.out.println("Bag is Full (Bag Capacity : 0-3)");
            return;
        }
        book[i++] = b;
        System.out.println("Book Added Successfully");
    }
    public static void removeBook(){
        if(i==0){
            System.out.println("No Books in Bag");
            return;
        }
        book[--i] = null;
        System.out.println("Book Removed Successfully");
    }
    public static boolean isBookAddable(){
        return i<4;
    }
    public static void detailsOfBookInBag(){
        if(i==0){
            System.out.println("No Books in Bag");
            return;
        }
        for(int j=0;j<i;j++){
            System.out.println("BOOK : "+(j+1));
            System.out.println("Name : "+book[j].name+" || Price : "+book[j].price+" || Author : "+book[j].author);
        }
    }
    public static void detailsOfBag(){
        System.out.println("DETAILS OF BAG");
        System.out.println("----------------------");
        System.out.println("Brand : "+brand);
        System.out.println("Price : "+price);
        System.out.println("Color : "+color);
        System.out.println("----------------------");
    }
}
