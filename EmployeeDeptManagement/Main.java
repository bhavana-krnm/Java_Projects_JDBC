package EmployeeDeptManagement;

import java.util.*;
import java.sql.*;

class Department{
    private int departmentId;
    private String departmentName;
    public Department(int departmentId,String departmentName){
        this.departmentId=departmentId;
        this.departmentName=departmentName;
    }
    public int getDepartmentId(){
        return departmentId;
    }
    public String getDepartmentName(){
        return departmentName;
    }
}

class Employee{
    private int employeeId;
    private String employeeName;
    private double salary;
    private int departmentId;
    public Employee(int employeeId,String employeeName,double salary,int departmentId){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.salary=salary;
        this.departmentId=departmentId;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public String getEmployeeName(){
        return employeeName;
    }
    public double getSalary(){
        return salary;
    }
    public int getDepartmentId(){
        return departmentId;
    }
    public double calculateBonus(){
        return 0;
    }
}

class Developer extends Employee{
    public Developer(int employeeId,String employeeName,double salary,int departmentId){
        super(employeeId,employeeName,salary,departmentId);
    }
    @Override
    public double calculateBonus(){
        return getSalary()*0.20;
    }
}

class Tester extends Employee{
    public Tester(int employeeId,String employeeName,double salary,int departmentId){
        super(employeeId,employeeName,salary,departmentId);
    }
    @Override
    public double calculateBonus(){
        return getSalary()*0.15;
    }
}

class Manager extends Employee{
    public Manager(int employeeId,String employeeName,double salary,int departmentId){
        super(employeeId,employeeName,salary,departmentId);
    }
    @Override
    public double calculateBonus(){
        return getSalary()*0.25;
    }
}

class DBConnection{
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/college_db","root","mysql@123Karanam");
        }
        catch(Exception e){
            System.out.println(e);
        }
        return null;
    }
}

class EmployeeDAO{
    public void insertDepartment(Department d){
        try{
            Connection con=DBConnection.getConnection();
            String query="insert into departments values(?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,d.getDepartmentId());
            ps.setString(2,d.getDepartmentName());
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void insertEmployee(Employee e){
        try{
            Connection con=DBConnection.getConnection();
            String query="insert into employees values(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,e.getEmployeeId());
            ps.setString(2,e.getEmployeeName());
            ps.setDouble(3,e.getSalary());
            ps.setInt(4,e.getDepartmentId());
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e1){
            System.out.println(e);
        }
    }

    public void searchEmployee(int employeeId){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from employees where employeeId=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,employeeId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println("ID : "+rs.getInt(1));
                System.out.println("Name : "+rs.getString(2));
                System.out.println("Salary : "+rs.getDouble(3));
                System.out.println("Department ID : "+rs.getInt(4));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void displayDepartmentWise(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from employees order by departmentId";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(4));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void displayEmployeeDepartment(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select e.employeeName,d.departmentName "+"from employees e "+"join departments d "+"on e.departmentId=d.departmentId";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println("Employee : "+rs.getString(1));
                System.out.println("Department : "+rs.getString(2));
                System.out.println("----------------");
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        Department d1=new Department(1,"IT");

        Developer dev=new Developer(101,"Bhavana",50000,1);
        Tester test=new Tester(102,"Rahul",40000,1);
        Manager mgr=new Manager(103,"Kiran",70000,1);

        EmployeeDAO dao=new EmployeeDAO();

        dao.insertDepartment(d1);

        dao.insertEmployee(dev);
        dao.insertEmployee(test);
        dao.insertEmployee(mgr);

        System.out.print("Enter Employee ID to Search: ");
        int employeeId=sc.nextInt();

        dao.searchEmployee(employeeId);

        System.out.println("\nDepartment Wise Employees");
        dao.displayDepartmentWise();

        System.out.println("\nEmployee With Department");
        dao.displayEmployeeDepartment();

        System.out.println("\nBonuses");

        Employee e1=dev;
        Employee e2=test;
        Employee e3=mgr;

        System.out.println(dev.getEmployeeName()+" Bonus : "+e1.calculateBonus());
        System.out.println(test.getEmployeeName()+" Bonus : "+e2.calculateBonus());
        System.out.println(mgr.getEmployeeName()+" Bonus : "+e3.calculateBonus());
    }
}