package Basic;

import java.sql.*;
import java.util.Scanner;

public class FetchByCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Category : ");
        String s = sc.nextLine();
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","Vishva@2005");
            PreparedStatement pst = con.prepareStatement("SELECT * FROM book WHERE author LIKE ?");){
            pst.setString(1,"%"+s+"%");
            try(ResultSet rs = pst.executeQuery()){
                while(rs.next()){
                    System.out.println(rs.getInt(1));
                    System.out.println(rs.getString(2));
                    System.out.println(rs.getString(3));
                    System.out.println(rs.getString(4));
                    System.out.println(rs.getDouble(5));
                    System.out.println(rs.getInt("quantity"));
                    System.out.println(rs.getString("description"));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
