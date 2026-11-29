package BankingSystem;

import java.sql.*;

class BankAccountDAO{

    public void insertAccount(BankAccount acc,String accountType){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into bank_accounts values(?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,acc.getAccountId());
            ps.setString(2,acc.getCustomerName());
            ps.setString(3,accountType);
            ps.setDouble(4,acc.getBalance());

            ps.executeUpdate();

            System.out.println("Account Inserted");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void searchAccount(int accountId){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from bank_accounts where accountId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,accountId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println("Account ID : "+rs.getInt(1));
                System.out.println("Customer Name : "+rs.getString(2));
                System.out.println("Account Type : "+rs.getString(3));
                System.out.println("Balance : "+rs.getDouble(4));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void deposit(int accountId,double amount){
        try{
            Connection con=DBConnection.getConnection();

            String query="update bank_accounts set balance=balance+? where accountId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setDouble(1,amount);
            ps.setInt(2,accountId);

            ps.executeUpdate();

            System.out.println("Amount Deposited");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void withdraw(int accountId,double amount){
        try{
            Connection con=DBConnection.getConnection();

            String query="update bank_accounts set balance=balance-? where accountId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setDouble(1,amount);
            ps.setInt(2,accountId);

            ps.executeUpdate();

            System.out.println("Amount Withdrawn");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}