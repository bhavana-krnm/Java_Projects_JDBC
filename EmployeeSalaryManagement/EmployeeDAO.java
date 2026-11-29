package EmployeeSalaryManagement;

import java.sql.*;

class EmployeeDAO{

    public void searchEmployee(int employeeId){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from employees where employee_id=?";

            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,employeeId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println("ID : "+rs.getInt("employee_id"));
                System.out.println("Name : "+rs.getString("employee_name"));
                System.out.println("Designation : "+rs.getString("designation"));
                System.out.println("Salary : "+rs.getDouble("salary"));
                System.out.println("Department : "+rs.getString("department"));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void updateSalary(int employeeId,double newSalary){
        try{
            Connection con=DBConnection.getConnection();

            String query="update employees set salary=? where employee_id=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setDouble(1,newSalary);
            ps.setInt(2,employeeId);

            ps.executeUpdate();

            System.out.println("Salary Updated");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void updateSalary(int employeeId,double currentSalary,double percentage){
        try{
            Connection con=DBConnection.getConnection();

            double newSalary=currentSalary+(currentSalary*percentage/100);

            String query="update employees set salary=? where employee_id=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setDouble(1,newSalary);
            ps.setInt(2,employeeId);

            ps.executeUpdate();

            System.out.println("Salary Updated Using Percentage");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}