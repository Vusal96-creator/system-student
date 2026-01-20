package Course;

public class OnlineCourse extends Course {


    public OnlineCourse(String courseName, double price) {
        super("Online Course", price);

    }


    @Override
    public void startCourse() {
        System.out.println("Online Course" + getCourseName());

    }
}
