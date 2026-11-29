package StudentAcademicManagement;

public class StudentMarks{
    private int markId;
    private int studentId;
    private String subject;
    private int marks;
    public StudentMarks(int markId,int studentId,String subject,int marks){
        this.markId=markId;
        this.studentId=studentId;
        this.subject=subject;
        this.marks=marks;
    }
    public int getStudentId(){
        return studentId;
    }
    public int getMarks(){
        return marks;
    }
    public void setMarks(int marks){
        this.marks=marks;
    }
}