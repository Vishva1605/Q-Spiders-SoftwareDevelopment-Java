package Basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete {
    public static void main(String[] args) {
        String SQL = "DELETE FROM book WHERE book_id = 1";
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","Vishva@2005");
            Statement st = con.createStatement();){
            int n = st.executeUpdate(SQL);
            System.out.println(n+" row affected");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
