public class CourseTest {
    public static void main(String[] args) {

        // Create Course object
        Course course = new Course(204512, "Programming II", "IT2045C");

        // Add students
        course.addStudent("Avazbek Akramov");
        course.addStudent("Bob Smith");
        course.addStudent("John Doe");

        // Access instance variables using accessors
        System.out.println("Course Number: " + course.getCourseNumber());
        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Course Code: " + course.getCourseCode());
        System.out.println("Enrolled Students: " + course.getEnrolledStudents());
    }
}
