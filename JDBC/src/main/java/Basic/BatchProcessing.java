package Basic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BatchProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How Many Times You Want to Loop : ");
        int count = sc.nextInt();
        try(Connection con = DBUtils.getConnection();
            PreparedStatement pst = con.prepareStatement("INSERT INTO book VALUES (?,?,?,?,?,?,?)");){
            for(int i=0;i<count;i++){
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
                System.out.println("--------------------------------------------------------");
                pst.setInt(1,book_id);
                pst.setString(2,tittle);
                pst.setString(3,author);
                pst.setString(4,category);
                pst.setDouble(5,price);
                pst.setInt(6,quantity);
                pst.setString(7,description);
                pst.addBatch();
            }
            pst.executeBatch();
            pst.clearBatch();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
