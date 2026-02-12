import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- STUDENT MANAGEMENT SYSTEM ----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.addStudent();
                    break;
                case 2:
                    service.viewStudents();
                    break;
                case 3:
                    service.deleteStudent();
                    break;
                case 4:
                    System.out.println("👋 Exiting...");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid Choice");
            }
        }
    }
}
