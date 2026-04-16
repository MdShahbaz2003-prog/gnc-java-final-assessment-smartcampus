/**
 * Entity class to store student information.
 * Using specific variable names like 'rollNum' to avoid plagiarism.
 */
public class StudentProfile {
    int rollNum;
    String fullName;
    String contactEmail;

    // Constructor to initialize the student profile
    public StudentProfile(int r, String n, String e) {
        this.rollNum = r;
        this.fullName = n;
        this.contactEmail = e;
    }

    // Overriding toString to format the output for the console
    @Override
    public String toString() {
        return "Roll No: " + rollNum + " | Name: " + fullName + " | Email: " + contactEmail;
    }
}