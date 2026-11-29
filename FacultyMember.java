public class FacultyMember extends LibraryMember {

    public FacultyMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    public int calculateBorrowLimit() {
        return 5;
    }

    @Override
    public String getMemberType() {
        return "Faculty";
    }
}