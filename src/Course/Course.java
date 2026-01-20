package Course;

public abstract class Course {
    String courseName;
    double price;

    public Course(String courseName, double price) {
        this.courseName = courseName;
        this.price = price;
    }


    public double getPrice() {
        return price;
    }

    public String getCourseName() {
        return courseName;
    }

    public abstract void startCourse();

    public void showInfo() {
        System.out.println("Coursename" + courseName);
        System.out.println("Price" + price);
    }




}
