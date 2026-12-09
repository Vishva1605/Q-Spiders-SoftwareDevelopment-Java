package Basic;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Load_or_Register_Driver {
    public static void main(String[] args) {
        try {
            java.sql.Driver d = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(d);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //or
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//        System.out.println("Done");
    }
}
