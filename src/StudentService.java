import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {
    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // ADD STUDENT
    public void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new Student(id, name, age, course));
        System.out.println("✅ Student Added Successfully");
    }

    // VIEW STUDENTS
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No Students Found");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // DELETE STUDENT
    public void deleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        students.removeIf(s -> s.getId() == id);
        System.out.println("🗑 Student Deleted (if ID existed)");
    }
}
