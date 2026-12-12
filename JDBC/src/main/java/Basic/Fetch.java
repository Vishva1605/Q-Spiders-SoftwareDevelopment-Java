package Basic;

import java.sql.*;

public class Fetch {
    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","Vishva@2005");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM book");){
            while(rs.next()){
                System.out.println(rs.getInt(1));
                System.out.println(rs.getString(2));
                System.out.println(rs.getString(3));
                System.out.println(rs.getString(4));
                System.out.println(rs.getDouble(5));
                System.out.println(rs.getInt("quantity"));
                System.out.println(rs.getString("description"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
