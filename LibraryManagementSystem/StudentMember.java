package LibraryManagementSystem;

class StudentMember extends LibraryMember{

    public StudentMember(int memberId,String memberName){
        super(memberId,memberName);
    }

    @Override
    int calculateBorrowLimit(){
        return 3;
    }
}