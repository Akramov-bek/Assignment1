import java.util.ArrayList;

public class Course {

    // Instance variables
    private long courseNumber;                 // 6-digit integer
    private String courseName;
    private String courseCode;                  // 7-character code
    private ArrayList<String> enrolledStudents;

    // Constructor
    public Course(long courseNumber, String courseName, String courseCode) {
        this.courseNumber = courseNumber;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.enrolledStudents = new ArrayList<>();
    }

    // Accessors (getters)
    public long getCourseNumber() {
        return courseNumber;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public ArrayList<String> getEnrolledStudents() {
        return enrolledStudents;
    }

    // Mutators (setters)
    public void setCourseNumber(long courseNumber) {
        this.courseNumber = courseNumber;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    // Method to add a student
    public void addStudent(String studentName) {
        enrolledStudents.add(studentName);
    }
}

