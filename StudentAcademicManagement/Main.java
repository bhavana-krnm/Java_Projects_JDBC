package StudentAcademicManagement;
import java.sql.*;
import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StudentDAO dao=new StudentDAO();
        dao.loadData();
        System.out.println("All Students");
        for(Student s:dao.students){
            System.out.println(
                    s.getStudentId()+" "+
                    s.getStudentName()+" "+
                    s.getDepartment()+" "+
                    s.getAge()
            );
        }
        System.out.print("Enter Student ID To Search : ");
        int searchId=sc.nextInt();
        if(dao.studentMap.containsKey(searchId)){
            System.out.println(dao.studentMap.get(searchId));
        }
        else{
            System.out.println("Student Not Found");
        }
        System.out.println("\nUnique Departments");
        for(String dept:dao.departments){
            System.out.println(dept);
        }
        System.out.println("\nUnique Sorted Marks");
        for(int mark:dao.marksSet){
            System.out.println(mark);
        }
        double total=0;
        for(StudentMarks sm:dao.marksList){
            total+=sm.getMarks();
        }
        System.out.println("\nAverage Marks : "+(total/dao.marksList.size()));
        System.out.println("\nStudents Scored Above 80");
        for(StudentMarks sm:dao.marksList){
            if(sm.getMarks()>80){
                System.out.println(dao.studentMap.get(sm.getStudentId())+" "+sm.getMarks());
            }
        }
        System.out.print("\nEnter Student ID To Update : ");
        int updateId=sc.nextInt();
        System.out.print("Enter New Marks : ");
        int newMarks=sc.nextInt();
        try{
            Connection con=DBConnection.getConnection();
            String query="update marks set marks=? where student_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,newMarks);
            ps.setInt(2,updateId);
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e){
            System.out.println("Error !!!!!!");
        }
        for(StudentMarks sm:dao.marksList){
            if(sm.getStudentId()==updateId){
                sm.setMarks(newMarks);
            }
        }
        dao.marksSet.clear();
        for(StudentMarks sm:dao.marksList){
            dao.marksSet.add(sm.getMarks());
        }
        System.out.print("\nEnter Student ID To Delete : ");
        int deleteId=sc.nextInt();
        try{
            Connection con=DBConnection.getConnection();
            String query="delete from students where student_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,deleteId);
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e){
            System.out.println("Error !!!!!");
        }
        dao.students.removeIf(
                s->s.getStudentId()==deleteId
        );
        dao.marksList.removeIf(
                m->m.getStudentId()==deleteId
        );
        dao.studentMap.remove(deleteId);
        System.out.println("\nStudent Academic Report");
        for(Student s:dao.students){
            System.out.println(
                    s.getStudentId()+" "+
                    s.getStudentName()+" "+
                    s.getDepartment()+" "+
                    s.getAge()
            );
        }
    }
}