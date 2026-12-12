package Projects.ProductManagementSystem;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws SQLException {
        System.out.println("\t\tWELCOME TO PRODUCT MANAGER");
        System.out.println("-------------------------------------------------");
        boolean isExit = false;
        do{
            System.out.println("\nPRODUCT MENU");
            System.out.println("-------------------------------------");
            System.out.println("1 | SEARCH PRODUCT BY ID");
            System.out.println("2 | SORT PRODUCT BY PRICE");
            System.out.println("3 | FETCH PRODUCT BY CATEGORY");
            System.out.println("4 | FETCH PRODUCT BY NAME");
            System.out.println("5 | FETCH PRODUCT BY PRICE RANGE");
            System.out.println("6 | INSERT PRODUCT");
            System.out.println("7 | UPDATE PRODUCT BY ID");
            System.out.println("8 | DELETE PRODUCT BY ID");
            System.out.println("9 | FETCH ALL PRODUCTS");
            System.out.println("10| EXIT");
            System.out.println("--------------------------------------\n");
            System.out.print("ENTER YOUR CHOICE : ");
            int choice = sc.nextInt();
            Product product = new Product();
            switch(choice){
                case 1 -> {
                    System.out.print("ENTER THE PRODUCT ID : ");
                    int productId = sc.nextInt();
                    String result = product.searchProductById(productId);
                    if(result.isEmpty()){
                        System.out.println("PRODUCT ID NOT FOUNT !");
                    }else{
                        System.out.println(result);
                    }
                }
                case 2 -> {
                    boolean e = false;
                    do{
                        System.out.println("\n1 | ASCENDING");
                        System.out.println("2 | DESCENDING");
                        System.out.println("3 | EXIT\n");
                        System.out.print("ENTER YOUR CHOICE : ");
                        int n = sc.nextInt();
                        List<String> productList = new ArrayList<>();
                        switch (n){
                            case 1 -> {
                                productList = product.sortProductsByPriceAsc();
                            }
                            case 2 -> {
                                productList = product.sortProductsByPriceDesc();
                            }
                            case 3 -> {
                                System.out.println("BACK TO PRODUCT MENU");
                                e = true;
                            }
                            default -> System.out.println("INVALID INPUT ! TRY AGAIN");
                        }
                        if(!e && !productList.isEmpty()){
                            for(String s : productList){
                                System.out.println(s);
                            }
                        }else{
                            System.out.println("CANNOT ABLE TO PERFORM SORT OPERATION");
                        }
                    }while(!e);
                }
                case 3 -> {
                    sc.nextLine();
                    System.out.print("ENTER THE CATEGORY : ");
                    String category = sc.nextLine();
                    List<String> productList = product.fetchProductsByCategory(category);
                    if(productList.isEmpty()){
                        System.out.println("NO PRODUCTS FOUND IN CATEGORY : "+category.toUpperCase());
                    }else{
                        for(String s : productList){
                            System.out.println(s);
                        }
                    }
                }
                case 4 -> {
                    sc.nextLine();
                    System.out.print("ENTER THE PRODUCT NAME : ");
                    String productName = sc.nextLine();
                    List<String> productList = product.fetchProductsByName(productName);
                    if(productList.isEmpty()){
                        System.out.println("No PRODUCTS FOUND IN THE NAME OF "+productName.toUpperCase());
                    }else{
                        for(String s : productList){
                            System.out.println(s);
                        }
                    }
                }
                case 5 -> {
                    System.out.println("ENTER PRICE RANGE");
                    System.out.print("FROM : ");
                    double from = sc.nextDouble();
                    System.out.print("To   : ");
                    double to = sc.nextDouble();
                    List<String> productList = product.fetchProductsByPriceRange(from,to);
                    if(productList.isEmpty()){
                        System.out.println("NO PRODUCTS FOUND IN BETWEEN "+from+".RS TO "+to+".RS");
                    }else{
                        for(String s : productList){
                            System.out.println(s);
                        }
                    }
                }
                case 6 -> {
                    System.out.print("ENTER PRODUCT ID          : ");
                    int id = sc.nextInt();sc.nextLine();
                    System.out.print("ENTER PRODUCT NAME        : ");
                    String name = sc.nextLine();
                    System.out.print("ENTER PRODUCT BRAND       : ");
                    String brand = sc.nextLine();
                    System.out.print("ENTER PRODUCT CATEGORY    : ");
                    String category = sc.nextLine();
                    System.out.print("ENTER PRODUCT PRICE       : ");
                    double price = sc.nextDouble();
                    System.out.print("ENTER PRODUCT RATING (0-5): ");
                    double rating = sc.nextDouble();
                    int row = product.insertProduct(id,name,brand,category,price,rating);
                    if(row==0){
                        System.out.println("CANNOT ABLE TO PERFORM INSERT OPERATION");
                    }else{
                        System.out.println("INSERT SUCCESSFUL : "+row+" ROWS AFFECTED");
                    }
                }
                case 7 -> {
                    boolean e = false;
                    do{
                        System.out.println("\n1 | PRODUCT NAME");
                        System.out.println("2 | PRODUCT BRAND");
                        System.out.println("3 | PRODUCT CATEGORY");
                        System.out.println("4 | PRODUCT PRICE");
                        System.out.println("5 | PRODUCT RATING");
                        System.out.println("6 | UPDATE ALL");
                        System.out.println("7 | EXIT\n");
                        System.out.print("ENTER YOUR CHOICE : ");
                        int n = sc.nextInt();
                        int result = 0;
                        int id = 0;
                        if(n>0 && n<7){
                            System.out.print("ENTER PRODUCT ID : ");
                            id = sc.nextInt();
                        }
                        switch(n){
                            case 1 -> {
                                sc.nextLine();
                                System.out.print("ENTER NEW PRODUCT NAME : ");
                                String name = sc.nextLine();
                                result = product.updateProductName(id,name);
                            }
                            case 2 -> {
                                sc.nextLine();
                                System.out.print("ENTER NEW PRODUCT BRAND : ");
                                String brand = sc.nextLine();
                                result = product.updateProductBrand(id,brand);
                            }
                            case 3 -> {
                                sc.nextLine();
                                System.out.print("ENTER NEW PRODUCT CATEGORY : ");
                                String category = sc.nextLine();
                                result = product.updateProductCategory(id,category);
                            }
                            case 4 -> {
                                System.out.print("ENTER NEW PRODUCT PRICE : ");
                                double price = sc.nextDouble();
                                result = product.updateProductPrice(id,price);
                            }
                            case 5 -> {
                                System.out.print("ENTER NEW PRODUCT RATING : ");
                                double rating = sc.nextDouble();
                                result = product.updateProductRating(id,rating);
                            }
                            case 6 -> {
                                sc.nextLine();
                                System.out.print("ENTER PRODUCT NAME        : ");
                                String name = sc.nextLine();
                                System.out.print("ENTER PRODUCT BRAND       : ");
                                String brand = sc.nextLine();
                                System.out.print("ENTER PRODUCT CATEGORY    : ");
                                String category = sc.nextLine();
                                System.out.print("ENTER PRODUCT PRICE       : ");
                                double price = sc.nextDouble();
                                System.out.print("ENTER PRODUCT RATING (0-5): ");
                                double rating = sc.nextDouble();
                                result = product.updateProduct(id,name,brand,category,price,rating);
                            }
                            case 7 -> {
                                System.out.println("BACK TO PRODUCT MENU");
                                e = true;
                            }
                            default -> {
                                System.out.println("INVALID INPUT ! TRY AGAIN");
                            }
                        }
                        if(!e && result!=0){
                            System.out.println("UPDATE SUCCESSFUL : "+result+" ROWS AFFECTED");
                        }else{
                            System.out.println("CANNOT ABLE TO PERFORM UPDATE OPERATION");
                        }
                    }while(!e);
                }
                case 8 -> {
                    System.out.print("ENTER PRODUCT ID : ");
                    int productId = sc.nextInt();
                    int result = product.deleteProductById(productId);
                    if(result==0){
                        System.out.println("CANNOT ABLE TO PERFORM DELETE OPERATION");
                    }else{
                        System.out.println("DELETE SUCCESSFUL : "+result+" ROWS AFFECTED");
                    }
                }
                case 9 -> {
                    List<String> productList = product.fetchAllProducts();
                    if(productList.isEmpty()){
                        System.out.println("NO PRODUCTS ARE THERE IN LIST");
                    }else{
                        for(String s : productList){
                            System.out.println(s);
                        }
                    }
                }
                case 10 -> isExit = true;
                default -> System.out.println("INVALID INPUT ! TRY AGAIN");
            }
        }while(!isExit);
        System.out.println("THANK YOU!");
    }
}
