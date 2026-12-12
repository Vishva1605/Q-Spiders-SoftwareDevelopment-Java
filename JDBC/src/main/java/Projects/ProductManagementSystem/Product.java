package Projects.ProductManagementSystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Product {
    // 1
    String searchProductById(int id){
        final String SQL = "SELECT * FROM product WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement ps = con.prepareStatement(SQL);){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating"));
                }else{
                    return "";
                }
            }
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return "";
    }
    // 2
    List<String> sortProductsByPriceAsc(){
        final String SQL = "SELECT * FROM product ORDER BY price ASC";
        List<String> list = new ArrayList<>();
        try(Connection con = Connect.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(SQL)){
            while(rs.next()){
                list.add(getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating")));
            }
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return list;
    }
    List<String> sortProductsByPriceDesc(){
        final String SQL = "SELECT * FROM product ORDER BY price DESC";
        List<String> list = new ArrayList<>();
        try(Connection con = Connect.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(SQL)){
            while(rs.next()){
                list.add(getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating")));
            }
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return list;
    }
    // 3
    List<String> fetchProductsByCategory(String category){
        final String SQL = "SELECT * FROM product WHERE category = ?";
        List<String> list = new ArrayList<>();
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL)){
            pst.setString(1,category);
            try(ResultSet rs = pst.executeQuery()){
                while(rs.next()){
                    list.add(getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating")));
                }
            }
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return list;
    }
    // 4
    List<String> fetchProductsByName(String name){
        final String SQL = "SELECT * FROM product WHERE name = ?";
        List<String> list = new ArrayList<>();
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL)){
            pst.setString(1,name);
            try(ResultSet rs = pst.executeQuery()){
                while(rs.next()){
                    list.add(getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating")));
                }
            }
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return list;
    }
    // 5
    List<String> fetchProductsByPriceRange(double from,double to){
        if(from>to){
            double temp = from;
            from = to;
            to = temp;
        }
        final String SQL = "SELECT * FROM product WHERE price BETWEEN ? AND ?";
        List<String> list = new ArrayList<>();
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL)){
            pst.setDouble(1,from);
            pst.setDouble(2,to);
            try(ResultSet rs = pst.executeQuery()){
                while(rs.next()){
                    list.add(getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating")));
                }
            }
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return list;
    }
    // 6
    int insertProduct(int id,String name,String brand,String category,double price,double rating){
        final String SQL = "INSERT INTO product VALUES(?,?,?,?,?,?)";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setInt(1,id);
            pst.setString(2,name);
            pst.setString(3,brand);
            pst.setString(4,category);
            pst.setDouble(5,price);
            pst.setDouble(6,rating);
            return pst.executeUpdate();
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    // 7
    int updateProductName(int id,String name){
        final String SQL = "UPDATE product SET name = ? WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setString(1,name);
            pst.setInt(2,id);
            return pst.executeUpdate();
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    int updateProductBrand(int id,String brand){
        final String SQL = "UPDATE product SET brand = ? WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setString(1,brand);
            pst.setInt(2,id);
            return pst.executeUpdate();
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    int updateProductCategory(int id,String category){
        final String SQL = "UPDATE product SET category = ? WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setString(1,category);
            pst.setInt(2,id);
        } catch (SQLException e) {
            Exception_Handling.handle(e);
        }
        return 0;
    }
    int updateProductPrice(int id,double price){
        final String SQL = "UPDATE product SET price = ? WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setDouble(1,price);
            pst.setInt(2,id);
            return pst.executeUpdate();
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    int updateProductRating(int id,double rating){
        final String SQL = "UPDATE product SET rating = ? WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setDouble(1,rating);
            pst.setInt(2,id);
            return pst.executeUpdate();
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    int updateProduct(int id,String name,String brand,String category,double price,double rating){
        final String SQL = "UPDATE product SET name=?, brand=?, category=?, price=?, rating=? WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL);){
            pst.setString(1,name);
            pst.setString(2,brand);
            pst.setString(3,category);
            pst.setDouble(4,price);
            pst.setDouble(5,rating);
            pst.setInt(6,id);
            return pst.executeUpdate();
        }catch(SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    // 8
    int deleteProductById(int id){
        final String SQL = "DELETE FROM product WHERE id = ?";
        try(Connection con = Connect.getConnection();
            PreparedStatement pst = con.prepareStatement(SQL)){
            pst.setInt(1,id);
            return pst.executeUpdate();
        }catch (SQLException e){
            Exception_Handling.handle(e);
        }
        return 0;
    }
    // 9
    List<String> fetchAllProducts(){
        final String SQL = "SELECT * FROM product";
        List<String> list = new ArrayList<>();
        try(Connection con = Connect.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(SQL)){
            while(rs.next()){
                list.add(getString(rs.getInt("id"),rs.getString("name"),rs.getString("brand"),rs.getString("category"),rs.getDouble("price"),rs.getInt("rating")));
            }
        }catch (SQLException e){
            Exception_Handling.handle(e);
        }
        return list;
    }


    static String getString(int id,String name,String brand,String category,double price,double rating){
        return "[ id = "+id+", name = "+name+", brand = "+brand+", category = "+category+", price = "+price+", rating = "+rating+" ]";
    }
}
