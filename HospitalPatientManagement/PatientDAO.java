package HospitalPatientManagement;

import java.sql.*;

class PatientDAO{

    public void registerPatient(Patient p){
        try{
            Connection con=DBConnection.getConnection();

            String query="insert into patients values(?,?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,p.getId());
            ps.setString(2,p.getName());
            ps.setInt(3,p.getAge());
            ps.setString(4,p.getDisease());
            ps.setString(5,p.getDoctorName());
            ps.setDouble(6,p.getConsultationFee());

            ps.executeUpdate();

            System.out.println("Patient Registered");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void displayPatients(){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from patients";

            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getInt(1)+" "
                        +rs.getString(2)+" "
                        +rs.getInt(3)+" "
                        +rs.getString(4)+" "
                        +rs.getString(5)+" "
                        +rs.getDouble(6));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void searchPatient(int patientId){
        try{
            Connection con=DBConnection.getConnection();

            String query="select * from patients where patientId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,patientId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                System.out.println("Patient ID : "+rs.getInt(1));
                System.out.println("Patient Name : "+rs.getString(2));
                System.out.println("Age : "+rs.getInt(3));
                System.out.println("Disease : "+rs.getString(4));
                System.out.println("Doctor : "+rs.getString(5));
                System.out.println("Fee : "+rs.getDouble(6));
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void updateDoctor(int patientId,String doctorName){
        try{
            Connection con=DBConnection.getConnection();

            String query="update patients set doctorName=? where patientId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setString(1,doctorName);
            ps.setInt(2,patientId);

            ps.executeUpdate();

            System.out.println("Doctor Assigned Successfully");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void deletePatient(int patientId){
        try{
            Connection con=DBConnection.getConnection();

            String query="delete from patients where patientId=?";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,patientId);

            ps.executeUpdate();

            System.out.println("Patient Deleted");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}