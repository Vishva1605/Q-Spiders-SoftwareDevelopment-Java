package Basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Establish_Connection {
    public static void main(String[] args) {
        final String SQL = "jdbc:mysql://localhost:3306/book_db";
        final String USERNAME = "root";
        final String PASSWORD = "Vishva@2005";
        try {
            java.sql.Driver d = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(d);
            Connection c = DriverManager.getConnection(SQL,USERNAME,PASSWORD);
            System.out.println(c);
            c.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
