package Basic;

import java.sql.*;

public class Use_ResultSet {
    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","Vishva@2005");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM book");){
            while(rs.next()){
                System.out.println("[ book_id = "+rs.getInt("book_id")+
                                    ", tittle = "+rs.getString("tittle")+
                                    ", author = "+rs.getString("author")+
                                    ", category = "+rs.getString("category")+
                                    ", price = "+rs.getDouble("price")+
                                    ", quantity = "+rs.getInt("quantity")+
                                    ", description = "+rs.getString("description")+" ]");
            }
        }catch (SQLException e){
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
