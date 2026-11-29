package VehicleRentalManagement;

import java.sql.*;
import java.util.*;

abstract class Vehicle{
    private int vehicleId;
    private String vehicleName;
    private String vehicleType;
    private double rentPerDay;
    private String availability;

    public Vehicle(int vehicleId,String vehicleName,String vehicleType,double rentPerDay,String availability){
        this.vehicleId=vehicleId;
        this.vehicleName=vehicleName;
        this.vehicleType=vehicleType;
        this.rentPerDay=rentPerDay;
        this.availability=availability;
    }
    public int getVehicleId(){
        return vehicleId;
    }
    public String getVehicleName(){
        return vehicleName;
    }
    public String getVehicleType(){
        return vehicleType;
    }
    public double getRentPerDay(){
        return rentPerDay;
    }
    public String getAvailability(){
        return availability;
    }
    abstract double calculateRent(int days);
}

class Car extends Vehicle{
    public Car(int vehicleId,String vehicleName,String vehicleType,double rentPerDay,String availability){
        super(vehicleId,vehicleName,vehicleType,rentPerDay,availability);
    }
    @Override
    public double calculateRent(int days){
        return getRentPerDay()*days;
    }
}

class Bike extends Vehicle{
    public Bike(int vehicleId,String vehicleName,String vehicleType,double rentPerDay,String availability){
        super(vehicleId,vehicleName,vehicleType,rentPerDay,availability);
    }
    @Override
    public double calculateRent(int days){
        return getRentPerDay()*days;
    }
}

class Truck extends Vehicle{
    public Truck(int vehicleId,String vehicleName,String vehicleType,double rentPerDay,String availability){
        super(vehicleId,vehicleName,vehicleType,rentPerDay,availability);
    }
    @Override
    public double calculateRent(int days){
        return getRentPerDay()*days;
    }
}

class DBConnection{
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college_db",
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

class VehicleDAO{
    public void insertVehicle(Vehicle v){
        try{
            Connection con=DBConnection.getConnection();
            String query="insert into vehicles values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,v.getVehicleId());
            ps.setString(2,v.getVehicleName());
            ps.setString(3,v.getVehicleType());
            ps.setDouble(4,v.getRentPerDay());
            ps.setString(5,v.getAvailability());
            ps.executeUpdate();
            System.out.println("Vehicle Added");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void displayAvailableVehicles(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from vehicles where availability='Available'";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println(rs.getInt(1)+" "
                        +rs.getString(2)+" "
                        +rs.getString(3)+" "
                        +rs.getDouble(4)+" "
                        +rs.getString(5));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void searchVehicle(int vehicleId){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from vehicles where vehicleId=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,vehicleId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println("Vehicle ID : "+rs.getInt(1));
                System.out.println("Vehicle Name : "+rs.getString(2));
                System.out.println("Vehicle Type : "+rs.getString(3));
                System.out.println("Rent Per Day : "+rs.getDouble(4));
                System.out.println("Availability : "+rs.getString(5));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void updateAvailability(int vehicleId){
        try{
            Connection con=DBConnection.getConnection();
            String query="update vehicles set availability='Rented' where vehicleId=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,vehicleId);
            ps.executeUpdate();
            System.out.println("Vehicle Rented Successfully");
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
        Car car=new Car(101,"Swift","Car",2000,"Available");
        Bike bike=new Bike(102,"Pulsar","Bike",800,"Available");
        Truck truck=new Truck(103,"Tata","Truck",5000,"Available");
        VehicleDAO dao=new VehicleDAO();
        dao.insertVehicle(car);
        dao.insertVehicle(bike);
        dao.insertVehicle(truck);
        System.out.println("Available Vehicles");
        dao.displayAvailableVehicles();
        System.out.print("Enter Vehicle ID To Search : ");
        int vehicleId=sc.nextInt();
        dao.searchVehicle(vehicleId);
        System.out.print("Enter Vehicle ID To Rent : ");
        int rentId=sc.nextInt();
        dao.updateAvailability(rentId);
        dao.searchVehicle(rentId);
        System.out.print("Enter Number Of Days : ");
        int days=sc.nextInt();
        System.out.println("Rental Charges");
        Vehicle v1=car;
        Vehicle v2=bike;
        Vehicle v3=truck;
        System.out.println(car.getVehicleName()+" Rent : "+v1.calculateRent(days));
        System.out.println(bike.getVehicleName()+" Rent : "+v2.calculateRent(days));
        System.out.println(truck.getVehicleName()+" Rent : "+v3.calculateRent(days));
    }
}