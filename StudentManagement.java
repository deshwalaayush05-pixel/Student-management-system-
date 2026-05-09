import java.util.Scanner;

class Student {
    String name = "Aayush";
    String course = "CSE";
    int marks = 85;
    int attended = 18;
    int totalClasses = 20;

    double getAttendance() {
        return (attended * 100.0) / totalClasses;
    }

    void showAttendance() {
        System.out.println("Attendance: " + getAttendance() + "%");
    }

    void showMarks() {
        System.out.println("Marks: " + marks);
    }

    void showCourse() {
        System.out.println("Course: " + course);
    }

    void showTimetable() {
        System.out.println("\n--- Timetable ---");
        System.out.println("Monday: Java");
        System.out.println("Tuesday: DBMS");
        System.out.println("Wednesday: DSA");
        System.out.println("Thursday: OS");
        System.out.println("Friday: CN");
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        // Login
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!(user.equals("admin") && pass.equals("1234"))) {
            System.out.println("Invalid Login!");
            return;
        }

        int choice;

        do {
            System.out.println("\n==== Student Dashboard ====");
            System.out.println("1. View Attendance");
            System.out.println("2. View Marks");
            System.out.println("3. View Course");
            System.out.println("4. View Timetable");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    s.showAttendance();
                    break;
                case 2:
                    s.showMarks();
                    break;
                case 3:
                    s.showCourse();
                    break;
                case 4:
                    s.showTimetable();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}