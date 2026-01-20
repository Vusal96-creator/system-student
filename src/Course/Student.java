package Course;

public class Student {
    private int id;
    private String name;
    private String surname;
    private Course course;

    public Student(int id, String name, String surname, Course course) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.course = course;

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Course getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    void showStudentInfo(){
        System.out.println("Course Name : " + course + "Id :" + id + "Surname : " + surname + " Name: " + name);
    }
}
