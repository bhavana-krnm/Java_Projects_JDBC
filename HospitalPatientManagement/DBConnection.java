package HospitalPatientManagement;

import java.sql.Connection;
import java.sql.DriverManager;

class DBConnection{

    private static final String URL="jdbc:mysql://localhost:3306/college_db";
    private static final String USER="root";
    private static final String PASSWORD="mysql@123Karanam";

    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(URL,USER,PASSWORD);
        }
        catch(Exception e){
            System.out.println(e);
        }
        return null;
    }
}