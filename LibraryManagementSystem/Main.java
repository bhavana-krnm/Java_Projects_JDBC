package LibraryManagementSystem;

import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        StudentMember s1=new StudentMember(101,"Bhavana");
        FacultyMember f1=new FacultyMember(201,"Rahul");

        System.out.println("Student Borrow Limit : "+s1.calculateBorrowLimit());
        System.out.println("Faculty Borrow Limit : "+f1.calculateBorrowLimit());

        LibraryDAO dao=new LibraryDAO();

        Book b1=new Book(1,"Java Programming","James Gosling",10);

        dao.addBook(b1);

        dao.registerMember(
                s1.getMemberId(),
                s1.getMemberName(),
                "Student"
        );

        dao.registerMember(
                f1.getMemberId(),
                f1.getMemberName(),
                "Faculty"
        );

        System.out.print("Enter Book ID to Search : ");
        int bookId=sc.nextInt();

        dao.searchBook(bookId);

        System.out.print("Enter Book ID to Issue : ");
        int issueId=sc.nextInt();

        dao.issueBook(issueId);

        System.out.println("Book Details After Issue");
        dao.searchBook(issueId);

        System.out.print("Enter Book ID to Return : ");
        int returnId=sc.nextInt();

        dao.returnBook(returnId);

        System.out.println("Book Details After Return");
        dao.searchBook(returnId);

        System.out.println("Available Books");
        dao.displayBooks();
    }
}