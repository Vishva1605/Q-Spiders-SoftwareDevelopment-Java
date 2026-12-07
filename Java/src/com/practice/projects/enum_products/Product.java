package com.practice.projects.enum_products;

public class Product {
    int productId;
    String name;
    double price;
    Category category;
    OrderStatus status;
    public Product(int productId,String name,double price,Category category,OrderStatus status){
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.category = category;
        this.status = status;
    }
}
