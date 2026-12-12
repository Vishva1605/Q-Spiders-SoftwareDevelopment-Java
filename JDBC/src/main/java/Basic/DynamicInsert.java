package Basic;

import java.sql.*;
import java.util.Scanner;

public class DynamicInsert {
    public static void main(String[] args) {
        String URL = "jdbc:mysql://localhost:3306/book_db";
        String USER = "root";
        String PASSWORD = "Vishva@2005";
        String SQL = "INSERT INTO book VALUES(?,?,?,?,?,?,?)";
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Id : ");
        int book_id = sc.nextInt();sc.nextLine();
        System.out.print("Enter Book tittle : ");
        String tittle = sc.nextLine();
        System.out.print("Enter Author Name : ");
        String author = sc.nextLine();
        System.out.print("Enter Book Category : ");
        String category = sc.nextLine();
        System.out.print("Enter Price : ");
        double price = sc.nextDouble();sc.nextLine();
        System.out.print("Enter Quantity : ");
        int quantity = sc.nextInt();sc.nextLine();
        System.out.print("Enter Description : ");
        String description = sc.nextLine();
        Connection con = null;
        PreparedStatement pst = null;
        try{
            java.sql.Driver d = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(d);
            con = DriverManager.getConnection(URL,USER,PASSWORD);
            pst = con.prepareStatement(SQL);
            pst.setInt(1,book_id);
            pst.setString(2,tittle);
            pst.setString(3,author);
            pst.setString(4,category);
            pst.setDouble(5,price);
            pst.setInt(6,quantity);
            pst.setString(7,description);
            int row = pst.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                pst.close();
                con.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
