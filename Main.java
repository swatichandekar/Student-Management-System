import java.util.ArrayList;
import java.util.Scanner;

// Model Class
class Student {
    private String studentId;
    private String name;
    private int age;
    private String grade;

    public Student(String studentId, String name, int age, String grade) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getStudentId() {
        return studentId;
    }

    public void displayInfo() {
        System.out.printf("%-10s %-20s %-5d %-10s%n", studentId, name, age, grade);
    }
}

// Service Class
class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    private void printHeader(String title) {
        System.out.println("----------------------------------------");
        System.out.println(title);
        System.out.println("----------------------------------------");
    }

    public void addStudent() {
        printHeader("ADD STUDENT");
        System.out.print("Student ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Grade: ");
        String grade = sc.nextLine();

        students.add(new Student(id, name, age, grade));
        System.out.println("\nStudent added successfully.\n");
    }

    public void viewStudents() {
        printHeader("VIEW STUDENTS");
        if (students.isEmpty()) {
            System.out.println("No students have been created yet.\n");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-10s%n", "ID", "Name", "Age", "Grade");
        for (Student s : students) {
            s.displayInfo();
        }
        System.out.println();
    }

    public void searchStudent() {
        printHeader("SEARCH STUDENT");
        if (students.isEmpty()) {
            System.out.println("No students available to search.\n");
            return;
        }
        System.out.print("Enter Student ID to search: ");
        String id = sc.nextLine();
        for (Student s : students) {
            if (s.getStudentId().equals(id)) {
                System.out.println("\nStudent found:");
                s.displayInfo();
                System.out.println();
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    public void removeStudent() {
        printHeader("REMOVE STUDENT");
        if (students.isEmpty()) {
            System.out.println("No students available to remove.\n");
            return;
        }
        System.out.print("Enter Student ID to remove: ");
        String id = sc.nextLine();
        for (Student s : students) {
            if (s.getStudentId().equals(id)) {
                students.remove(s);
                System.out.println("Student removed successfully.\n");
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    public void run() {
        while (true) {
            printHeader("STUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();
            System.out.println();

            switch (choice) {
                case "1": addStudent(); break;
                case "2": viewStudents(); break;
                case "3": searchStudent(); break;
                case "4": removeStudent(); break;
                case "5": System.out.println("Exiting... Goodbye!"); return;
                default: System.out.println("Invalid choice!\n");
            }
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        new StudentManagementSystem().run();
    }
}
