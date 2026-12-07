package com.practice.java8.constructor_method_reference;

public class Main3 {
    public static void main(String[] args) {
        ProductCreator p = Product::new;
        p.create("Cycle",7000);
    }
}
class Product{
    String name;
    double price;
    Product(String name,double price){
        this.name = name;
        this.price = price;
        System.out.println("Name : "+name+" | Price : "+price);
    }
}
@FunctionalInterface
interface ProductCreator{
    Product create(String name,double price);
}