package ProductInventorySystem;

import java.sql.*;

class ProductDAO implements ProductOperations{

    public void addProduct(Product p){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into products values(?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,p.getProductId());
            ps.setString(2,p.getProductName());
            ps.setString(3,p.getCategory());
            ps.setDouble(4,p.getPrice());
            ps.setInt(5,p.getStockQuantity());

            ps.executeUpdate();

            System.out.println("Product Added");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void viewProducts(){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from products";

            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getInt(1)+" "
                        +rs.getString(2)+" "
                        +rs.getString(3)+" "
                        +rs.getDouble(4)+" "
                        +rs.getInt(5));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void searchProduct(int productId){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from products where productId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,productId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println("ID : "+rs.getInt(1));
                System.out.println("Name : "+rs.getString(2));
                System.out.println("Category : "+rs.getString(3));
                System.out.println("Price : "+rs.getDouble(4));
                System.out.println("Stock : "+rs.getInt(5));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void updateProduct(int productId,double price){
        try{
            Connection con=DBConnection.getConnection();

            String query="update products set price=? where productId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setDouble(1,price);
            ps.setInt(2,productId);

            ps.executeUpdate();

            System.out.println("Product Updated");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void deleteProduct(int productId){
        try{
            Connection con=DBConnection.getConnection();

            String query="delete from products where productId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,productId);

            ps.executeUpdate();

            System.out.println("Product Deleted");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void lowStockProducts(){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from products where stockQuantity<10";

            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs=ps.executeQuery();

            System.out.println("Low Stock Products");

            while(rs.next()){
                System.out.println(rs.getInt(1)+" "
                        +rs.getString(2)+" "
                        +rs.getInt(5));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}