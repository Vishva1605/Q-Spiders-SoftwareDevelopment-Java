package Basic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Create_Table {
    public static void main(String[] args) {
        try(Connection con = DBUtils.getConnection();
            Statement st = con.createStatement();){
//            boolean n = st.execute("""
//                                        CREATE TABLE product(
//                                            id INT,
//                                            name VARCHAR(45),
//                                            price DOUBLE
//                                        );""");
//            boolean n = st.execute("INSERT INTO product VALUE(1,'vishva',8.5)");
            boolean n = st.execute("SELECT * FROM product");
            System.out.println(n);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
