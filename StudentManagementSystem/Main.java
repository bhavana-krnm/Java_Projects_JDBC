class Main{
    public static void main(String[] args){
        Student s1=new Student(101,"Rahul Kumar",20,"CSE","rahul@gmail.com");
        StudentDAO dao=new StudentDAO();
        dao.insertStudent(s1);
        System.out.println("\nStudent Records\n");
        dao.displayStudents();
    }
}