package com.practice.projects.enum_products;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Product[] products = new Product[6];
        products[0] = new Product(1001,"Samsung",35000,Category.ELECTRONICS,OrderStatus.PLACED);
        products[1] = new Product(1002,"Apple",135000,Category.ELECTRONICS,OrderStatus.DELIVERED);
        products[2] = new Product(1003,"Vivo",15000,Category.ELECTRONICS,OrderStatus.CANCELLED);
        products[3] = new Product(1004,"Shampoo",25000,Category.GROCERY,OrderStatus.PLACED);
        products[4] = new Product(1005,"Tshirt",200,Category.CLOTHING,OrderStatus.CANCELLED);
        products[5] = new Product(1006,"shirt",500,Category.CLOTHING,OrderStatus.DELIVERED);
        boolean exit = false;
        do{
            System.out.println("MENU");
            System.out.println("---------------------------------");
            System.out.println(" 1 | DISPLAY PRODUCTS");
            System.out.println(" 2 | DISPLAY ELECTRONICS");
            System.out.println(" 3 | DISPLAY DELIVERED");
            System.out.println(" 4 | EXPENSIVE PRODUCT");
            System.out.println(" 5 | TOTAL PRICE OF DELIVERED");
            System.out.println(" 6 | CANCELLED COUNT");
            System.out.println(" 7 | EXIT");
            System.out.println("----------------------------------");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();sc.nextLine();
            switch(choice){
                case 1 -> {
                    System.out.println("PRODUCTS");
                    for(Product p : products){
                        if(p!=null) {
                            System.out.println("-----------------------");
                            System.out.println("ProductId      : " + p.productId);
                            System.out.println("ProductName    : " + p.name);
                            System.out.println("Price          : " + p.price);
                            System.out.println("Category       : " + p.category);
                            System.out.println("Ordered Status : " + p.status);
                            System.out.println("-----------------------");
                        }
                    }
                }
                case 2 -> {
                    System.out.println("ELECTRONICS");
                    for(Product p : products){
                        if(p!=null && p.category == Category.ELECTRONICS){
                            System.out.println("-----------------------");
                            System.out.println("ProductId      : " + p.productId);
                            System.out.println("ProductName    : " + p.name);
                            System.out.println("Price          : " + p.price);
                            System.out.println("Category       : " + p.category);
                            System.out.println("Ordered Status : " + p.status);
                            System.out.println("-----------------------");
                        }
                    }
                }
                case 3 -> {
                    System.out.println("DELIVERED");
                    for(Product p : products){
                        if(p!=null && p.status == OrderStatus.DELIVERED){
                            System.out.println("-----------------------");
                            System.out.println("ProductId      : " + p.productId);
                            System.out.println("ProductName    : " + p.name);
                            System.out.println("Price          : " + p.price);
                            System.out.println("Category       : " + p.category);
                            System.out.println("Ordered Status : " + p.status);
                            System.out.println("-----------------------");
                        }
                    }
                }
                case 4 -> {
                    String name = "";
                    double max = 0;
                    for(Product p : products){
                        if(p!=null && p.price>max){
                            name = p.name;
                            max = p.price;
                        }
                    }
                    System.out.println("Most Expensive Product is "+name+" Of Price : "+max);
                }
                case 5 -> {
                    double total = 0;
                    for(Product p : products){
                        if(p!=null && p.status==OrderStatus.DELIVERED){
                            total += p.price;
                        }
                    }
                    System.out.println("Total Price Of Delivered : "+total);
                }
                case 6 -> {
                    int count = 0;
                    for(Product p : products){
                        if(p!=null && p.status==OrderStatus.CANCELLED){
                            count++;
                        }
                    }
                    System.out.println("Total Count Of Products Cancelled : "+count);
                }
                case 7 -> {
                    exit = true;
                }
            }
        }while(!exit);
        System.out.println("Thank You!");
    }
}
