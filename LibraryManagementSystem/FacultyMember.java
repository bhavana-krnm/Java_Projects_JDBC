package LibraryManagementSystem;

class FacultyMember extends LibraryMember{

    public FacultyMember(int memberId,String memberName){
        super(memberId,memberName);
    }

    @Override
    int calculateBorrowLimit(){
        return 5;
    }
}