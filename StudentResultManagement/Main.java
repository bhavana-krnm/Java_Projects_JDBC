package StudentResultManagement;

import java.sql.*;
import java.util.*;

class StudentResult{
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;
    public StudentResult(int resultId,int studentId,String studentName,String subject,int marks,String result){
        this.resultId=resultId;
        this.studentId=studentId;
        this.studentName=studentName;
        this.subject=subject;
        this.marks=marks;
        this.result=result;
    }
    public int getResultId(){
        return resultId;
    }
    public int getStudentId(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public String getSubject(){
        return subject;
    }
    public int getMarks(){
        return marks;
    }
    public String getResult(){
        return result;
    }
}

interface ResultOperations{
    void insertResult(StudentResult s);
    void retrieveResult(int studentId);
    void updateMarks(int studentId,int marks);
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

class ResultDAO implements ResultOperations{
    public void insertResult(StudentResult s){
        try{
            Connection con=DBConnection.getConnection();
            String query="insert into exam_results values(?,?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,s.getResultId());
            ps.setInt(2,s.getStudentId());
            ps.setString(3,s.getStudentName());
            ps.setString(4,s.getSubject());
            ps.setInt(5,s.getMarks());
            ps.setString(6,s.getResult());
            ps.executeUpdate();
            System.out.println("Result Inserted");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void retrieveResult(int studentId){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from exam_results where studentId=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,studentId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println("Student ID : "+rs.getInt(2));
                System.out.println("Student Name : "+rs.getString(3));
                System.out.println("Subject : "+rs.getString(4));
                System.out.println("Marks : "+rs.getInt(5));
                System.out.println("Result : "+rs.getString(6));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void updateMarks(int studentId,int marks){
        try{
            Connection con=DBConnection.getConnection();
            String result=(marks>=35)?"Pass":"Fail";
            String query="update exam_results set marks=?,result=? where studentId=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,marks);
            ps.setString(2,result);
            ps.setInt(3,studentId);
            ps.executeUpdate();
            System.out.println("Marks Updated");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void displayAbove80(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from exam_results where marks>80";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println(rs.getString(3)+" : "+rs.getInt(5));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void averageMarks(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select avg(marks) from exam_results";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                System.out.println("Average Marks : "+rs.getDouble(1));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void highestMarks(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select max(marks) from exam_results";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                System.out.println("Highest Marks : "+rs.getInt(1));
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
        ResultDAO dao=new ResultDAO();
        StudentResult s1=new StudentResult(
            7,
            108,
            "Bhavana",
            "Java",
            85,
            "Pass"
        );
        dao.insertResult(s1);
        System.out.print("Enter Student ID to Search : ");
        int studentId=sc.nextInt();
        dao.retrieveResult(studentId);
        System.out.print("Enter Student ID to Update : ");
        int updateId=sc.nextInt();
        System.out.print("Enter New Marks : ");
        int marks=sc.nextInt();
        dao.updateMarks(updateId,marks);
        System.out.println("Updated Result");
        dao.retrieveResult(updateId);
        System.out.println("Students Scored Above 80");
        dao.displayAbove80();
        dao.averageMarks();
        dao.highestMarks();
    }
}