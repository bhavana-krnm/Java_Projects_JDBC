package EmployeeDeptHashmap;

import java.sql.*;
import java.util.*;

class Employee{
    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    public Employee(int employeeId,String employeeName,String department,double salary){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.department=department;
        this.salary=salary;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public String getEmployeeName(){
        return employeeName;
    }
    public String getDepartment(){
        return department;
    }
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
}

class DBConnection{
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/user",
                "root",
                "mysql@123Karanam"
            );
        }
        catch(Exception e){
            System.out.println(e);
        }
        return null;
    }
}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,Employee> employees=new HashMap<>();
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from employees";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Employee e=new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );
                employees.put(e.getEmployeeId(),e);
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("\nAll Employees");
        for(Map.Entry<Integer,Employee> entry:employees.entrySet()){
            Employee e=entry.getValue();
            System.out.println(
                entry.getKey()+" "+
                e.getEmployeeName()+" "+
                e.getDepartment()+" "+
                e.getSalary()
            );
        }
        System.out.print("\nEnter Employee ID To Search : ");
        int searchId=sc.nextInt();
        Employee emp=employees.get(searchId);
        if(emp!=null){
            System.out.println("Employee Found");
            System.out.println(emp.getEmployeeName()+" "
                    +emp.getDepartment()+" "
                    +emp.getSalary());
        }
        else{
            System.out.println("Employee Not Found");
        }
        System.out.print("\nEnter Employee ID To Check : ");
        int checkId=sc.nextInt();
        if(employees.containsKey(checkId)){
            System.out.println("Employee Exists");
        }
        else{
            System.out.println("Employee Does Not Exist");
        }
        System.out.print("\nEnter Employee ID To Update Salary : ");
        int updateId=sc.nextInt();
        System.out.print("Enter New Salary : ");
        double newSalary=sc.nextDouble();
        try{
            Connection con=DBConnection.getConnection();
            String query="update employees set salary=? where employee_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setDouble(1,newSalary);
            ps.setInt(2,updateId);
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
        Employee updateEmp=employees.get(updateId);
        if(updateEmp!=null){
            updateEmp.setSalary(newSalary);
            employees.put(updateId,updateEmp);
            System.out.println("Salary Updated");
        }
        sc.nextLine();
        System.out.print("\nEnter Department : ");
        String dept=sc.nextLine();
        System.out.println("Employees In "+dept+" Department");
        for(Employee e:employees.values()){
            if(e.getDepartment().equalsIgnoreCase(dept)){
                System.out.println(
                    e.getEmployeeId()+" "+
                    e.getEmployeeName()+" "+
                    e.getSalary()
                );
            }
        }
        System.out.print("\nEnter Employee ID To Remove : ");
        int removeId=sc.nextInt();
        employees.remove(removeId);
        System.out.println("Employee Removed From HashMap");
        System.out.println("\nRemaining Employees");
        for(Map.Entry<Integer,Employee> entry:employees.entrySet()){
            Employee e=entry.getValue();
            System.out.println(
                entry.getKey()+" "+
                e.getEmployeeName()+" "+
                e.getDepartment()+" "+
                e.getSalary()
            );
        }
    }
}
