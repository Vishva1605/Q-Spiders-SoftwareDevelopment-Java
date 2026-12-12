package Projects.ProductManagementSystem;

import java.sql.SQLException;

public class Exception_Handling{
    static void handle(SQLException e){
        System.out.println("DATABASE ERROR!");
        System.out.println("MESSAGE    : "+e.getMessage());
        System.out.println("SQL STATE  : "+e.getSQLState());
        System.out.println("ERROR CODE : "+e.getErrorCode());
    }
}
