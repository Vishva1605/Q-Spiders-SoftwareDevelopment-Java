package Basic;

import com.mysql.cj.jdbc.ClientPreparedStatement;

import java.sql.*;
import java.util.Scanner;

public class Prepared_Statement {
    public static void main(String[] args) {
        String URL = "jdbc:mysql://localhost:3306/book_db";
        String USER = "root";
        String PASSWORD = "Vishva@2005";
        String SQL = "UPDATE book SET quantity = ?,price = ? WHERE book_id = ?";
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Id : ");
        int book_id = sc.nextInt();sc.nextLine();
        System.out.print("Enter Quantity : ");
        int quantity = sc.nextInt();sc.nextLine();
        System.out.print("Enter Price : ");
        double price = sc.nextDouble();sc.nextLine();
        try(Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setInt(1,quantity);
            pst.setDouble(2,price);
            pst.setInt(3,book_id);
            int row = pst.executeUpdate();
            System.out.println(pst);
            if(row==0){
                System.out.println("Query Doesn't return anything");
            }else{
                System.out.println(row+" rows affected");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
