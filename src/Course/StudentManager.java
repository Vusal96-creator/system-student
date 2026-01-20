package Course;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManager implements Payment {
    List<Student> students = new ArrayList<>();

    public void addStudents (Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student Id already exists");
            }
        }
        students.add(student);
    }

    void updateStudent(int id, Scanner scanner){
        for (Student s: students){
            if(s.getId()== id ){
                System.out.println("Yeni adinizi daxil edin");
                String name = scanner.nextLine();
                s.setName(name);
                System.out.println("Student Updated");
                return;
            }
        }
    }

    void deleteStudent ( int id) {
        for (Student s : students){
            if (id == s.getId()){
                students.remove(s);
                System.out.println("Studnent was erased from system");
                return;
            }
            System.out.println("Studnent is not existed in the system ");
        }
    }

    @Override
    public void makePayment(double amount) {

    }
}
