package Course;

public class OfflineCourse extends Course {
    public OfflineCourse(String courseName, double price) {
        super("Offline Course", price);
    }

    @Override
    public String getCourseName() {
        return courseName;
    }

    @Override
    public void startCourse() {
        System.out.println("Offline Course " + getCourseName());
    }
}
