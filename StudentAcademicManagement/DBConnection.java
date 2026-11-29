package StudentAcademicManagement;

import java.sql.*;

public class DBConnection{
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