package Basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {
    public static void main(String[] args) {
        final String SQL  ;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","Vishva@2005");
                Statement st = con.createStatement();){
                st.executeUpdate("UPDATE book SET quantity = 5,price = 7500 WHERE book_id = 1");
                System.out.println("Done");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
