// Member.java
// This class represents a member of the library with basic details.
public class Member {

    public String memberId;
    public String firstName;
    public String lastName;

    public Member(String memberId, String firstName, String lastName) {
        this.memberId = memberId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String toString() {
        return memberId + " " + firstName + " " + lastName;
    }
}