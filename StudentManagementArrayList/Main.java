package StudentManagementArrayList;

import java.sql.*;
import java.util.*;

class Student{
    private int studentId;
    private String studentName;
    private String department;
    private int age;
    private double marks;
    public Student(int studentId,String studentName,String department,int age,double marks){
        this.studentId=studentId;
        this.studentName=studentName;
        this.department=department;
        this.age=age;
        this.marks=marks;
    }
    public int getStudentId(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public String getDepartment(){
        return department;
    }
    public int getAge(){
        return age;
    }
    public double getMarks(){
        return marks;
    }
    public void setMarks(double marks){
        this.marks=marks;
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

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<>();
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from students";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Student s=new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );
                students.add(s);
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }

        System.out.println("All Students");
        for(Student s:students){
            System.out.println(s.getStudentId()+" "
                    +s.getStudentName()+" "
                    +s.getDepartment()+" "
                    +s.getAge()+" "
                    +s.getMarks());
        }

        System.out.print("Enter Student ID To Search : ");
        int searchId=sc.nextInt();
        for(Student s:students){
            if(s.getStudentId()==searchId){
                System.out.println("Student Found");
                System.out.println(s.getStudentName()+" "+s.getMarks());
            }
        }

        sc.nextLine();

System.out.print("Enter Department : ");
String dept=sc.nextLine();

System.out.println("Students in "+dept+" Department");

for(Student s:students){
    if(s.getDepartment().equalsIgnoreCase(dept)){
        System.out.println(s.getStudentId()+" "
                +s.getStudentName()+" "
                +s.getMarks());
    }
}
        System.out.print("Enter Student ID To Update : ");
        int updateId=sc.nextInt();
        System.out.print("Enter New Marks : ");
        double newMarks=sc.nextDouble();
        try{
            Connection con=DBConnection.getConnection();
            String query="update students set marks=? where student_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setDouble(1,newMarks);
            ps.setInt(2,updateId);
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }

        for(Student s:students){
            if(s.getStudentId()==updateId){
                s.setMarks(newMarks);
            }
        }

        System.out.print("Enter Student ID To Delete : ");
        int deleteId=sc.nextInt();
        try{
            Connection con=DBConnection.getConnection();
            String query="delete from students where student_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,deleteId);
            int rows=ps.executeUpdate();
            if(rows>0){
                Iterator<Student> it=students.iterator();
                while(it.hasNext()){
                    Student s=it.next();
                    if(s.getStudentId()==deleteId){
                        it.remove();
                    }
                }
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Total Students : "+students.size());
        System.out.println("Remaining Students");
        for(Student s:students){
            System.out.println(s.getStudentId()+" "
                    +s.getStudentName()+" "
                    +s.getDepartment()+" "
                    +s.getAge()+" "
                    +s.getMarks());
        }
    }
}