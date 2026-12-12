package Projects.ProductManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
//    private static Connection con = null;
    static Connection getConnection() throws SQLException {
//        if(con==null || con.isClosed()){
//            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","Vishva@2005");
//            System.out.println("NEW CONNECTION");
//        }
//        return con;
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","Vishva@2005");
    }
}
