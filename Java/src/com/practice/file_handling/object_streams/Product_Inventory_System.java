package com.practice.file_handling.object_streams;

import java.io.*;

public class Product_Inventory_System {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/object_streams/text_files/products.txt");
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))){
            Product[] products = new Product[5];
            products[0] = new Product(1,"samsung",50000,5);
            products[1] = new Product(2,"vivo",20000,10);
            products[2] = new Product(3,"motorola",300000,8);
            products[3] = new Product(4,"infinix",15000,7);
            products[4] = new Product(5,"realme",25000,13);
            for(Product p : products){
                oos.writeObject(p);
            }
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
                while(true){
                    try{
                        Product p = (Product) ois.readObject();
                        if(p.getQuantity()<10){
                            System.out.println(p+"{Inventory Value = "+(p.getQuantity()*p.getPrice())+"}");
                        }
                    }catch (EOFException e){
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
