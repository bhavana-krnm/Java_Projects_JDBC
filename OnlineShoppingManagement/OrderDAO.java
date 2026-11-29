package OnlineShoppingManagement;

import java.sql.*;

class OrderDAO{

    public void addCustomer(Customer c){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into customers values(?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,c.getCustomerId());
            ps.setString(2,c.getCustomerName());

            ps.executeUpdate();

            System.out.println("Customer Added");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void addProduct(Product p){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into products values(?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,p.getProductId());
            ps.setString(2,p.getProductName());
            ps.setDouble(3,p.getPrice());

            ps.executeUpdate();

            System.out.println("Product Added");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void addOrder(Order o){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into orders values(?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,o.getOrderId());
            ps.setInt(2,o.getCustomer().getCustomerId());
            ps.setInt(3,o.getProduct().getProductId());
            ps.setInt(4,o.getQuantity());
            ps.setDouble(5,o.getTotalAmount());

            ps.executeUpdate();

            System.out.println("Order Placed Successfully");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void viewOrders(){
        try{
            Connection con=DBConnection.getConnection();

            String query="""
                select c.customerName,
                       p.productName,
                       o.quantity,
                       o.totalAmount
                from orders o
                join customers c
                on o.customerId=c.customerId
                join products p
                on o.productId=p.productId
                """;

            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println("Customer : "+rs.getString(1));
                System.out.println("Product : "+rs.getString(2));
                System.out.println("Quantity : "+rs.getInt(3));
                System.out.println("Total Amount : "+rs.getDouble(4));
                System.out.println("-------------------");
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}