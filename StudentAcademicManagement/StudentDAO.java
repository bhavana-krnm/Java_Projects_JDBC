package StudentAcademicManagement;

import java.sql.*;
import java.util.*;

public class StudentDAO{
    public ArrayList<Student> students=new ArrayList<>();
    public ArrayList<StudentMarks> marksList=new ArrayList<>();
    public HashSet<String> departments=new HashSet<>();
    public HashMap<Integer,String> studentMap=new HashMap<>();
    public TreeSet<Integer> marksSet=new TreeSet<>();

    public void loadData(){
        try{
            Connection con=DBConnection.getConnection();
            String query1="select * from students";
            PreparedStatement ps1=con.prepareStatement(query1);
            ResultSet rs1=ps1.executeQuery();
            while(rs1.next()){
                Student s=new Student(
                        rs1.getInt("student_id"),
                        rs1.getString("student_name"),
                        rs1.getString("department"),
                        rs1.getInt("age")
                );
                students.add(s);
                departments.add(s.getDepartment());
                studentMap.put(
                        s.getStudentId(),
                        s.getStudentName()
                );
            }
            String query2="select * from marks";
            PreparedStatement ps2=con.prepareStatement(query2);
            ResultSet rs2=ps2.executeQuery();
            while(rs2.next()){
                StudentMarks sm=new StudentMarks(
                        rs2.getInt("mark_id"),
                        rs2.getInt("student_id"),
                        rs2.getString("subject"),
                        rs2.getInt("marks")
                );
                marksList.add(sm);
                marksSet.add(sm.getMarks());
            }
            con.close();
        }
        catch(Exception e){
            System.out.println("Error !!!!!");
        }
    }
}