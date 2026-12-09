package Basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert {
    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","Vishva@2005");
            Statement st = con.createStatement();
            ){
            System.out.println(con);
            System.out.println(st);

            st.executeUpdate("insert into book values (1,'Harry Potter','JK Roling','Fantacy',9000,10,'Magic book')");
            System.out.println("Data Inserted");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
