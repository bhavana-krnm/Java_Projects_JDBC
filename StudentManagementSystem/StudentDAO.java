import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class StudentDAO{
    public void insertStudent(Student s){
        try{
            Connection con=DBConnection.getConnection();
            String query="insert into students values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,333);
            ps.setString(2,"Bhanaa");
            ps.setInt(3,32);
            ps.setString(4,"AI");
            ps.setString(5,"bhanaa@gmail.com");
            int rows=ps.executeUpdate();
            if(rows>0){
                System.out.println("Student Inserted Successfully");
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
    public void displayStudents(){
        try{
            Connection con=DBConnection.getConnection();
            String query="select * from students";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println("ID : "+rs.getInt("studentId"));
                System.out.println("Name : "+rs.getString("studentName"));
                System.out.println("Age : "+rs.getInt("age"));
                System.out.println("Department : "+rs.getString("department"));
                System.out.println("Email : "+rs.getString("email"));
                System.out.println("--------------------");
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}