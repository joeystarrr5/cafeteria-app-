import java.util.Scanner;

public class AuthenticationService {
    private StudentManager studentManager;
    private StaffManager staffManager;
    private Scanner scanner;

    public AuthenticationService(StudentManager studentManager, StaffManager staffManager) {
        this.studentManager = studentManager;
        this.staffManager = staffManager;
        this.scanner = new Scanner(System.in);
    }

    public Student studentLogin() {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        Student student = studentManager.get(studentId);
        if (student != null) {
            System.out.println("Login successful! Welcome " + student.getName());
            return student;
        } else {
            System.out.println("Student ID not found!");
            return null;
        }
    }

    public Staff staffLogin() {
        System.out.print("Enter staff ID: ");
        String staffId = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Staff staff = staffManager.login(staffId, password);
        if (staff != null) {
            System.out.println("Login successful! Welcome " + staff.getName());
            return staff;
        } else {
            System.out.println("Invalid staff ID or password!");
            return null;
        }
    }
}