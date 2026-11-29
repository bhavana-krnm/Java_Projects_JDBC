package LibraryManagementSystem;

import java.sql.*;

class LibraryDAO{

    public void addBook(Book b){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into books values(?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,b.getBookId());
            ps.setString(2,b.getBookName());
            ps.setString(3,b.getAuthor());
            ps.setInt(4,b.getAvailableCopies());

            ps.executeUpdate();

            System.out.println("Book Added");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void registerMember(int memberId,String memberName,String memberType){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into members values(?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,memberId);
            ps.setString(2,memberName);
            ps.setString(3,memberType);

            ps.executeUpdate();

            System.out.println("Member Registered");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void searchBook(int bookId){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from books where bookId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,bookId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println("Book ID : "+rs.getInt(1));
                System.out.println("Book Name : "+rs.getString(2));
                System.out.println("Author : "+rs.getString(3));
                System.out.println("Available Copies : "+rs.getInt(4));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void issueBook(int bookId){
        try{
            Connection con=DBConnection.getConnection();

            String query="update books set availableCopies=availableCopies-1 where bookId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,bookId);

            ps.executeUpdate();

            System.out.println("Book Issued");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void returnBook(int bookId){
        try{
            Connection con=DBConnection.getConnection();

            String query="update books set availableCopies=availableCopies+1 where bookId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,bookId);

            ps.executeUpdate();

            System.out.println("Book Returned");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void displayBooks(){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from books";

            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getInt(1)+" "
                        +rs.getString(2)+" "
                        +rs.getString(3)+" "
                        +rs.getInt(4));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}