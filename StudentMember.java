public class StudentMember extends LibraryMember {

    public StudentMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    public int calculateBorrowLimit() {
        return 3;
    }

    @Override
    public String getMemberType() {
        return "Student";
    }
}