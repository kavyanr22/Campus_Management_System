import java.util.ArrayList;
import java.util.Scanner;

// Student Class
class Student {
    int id;
    String name;
    String department;
    int year;

    Student(int id, String name, String department, int year) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.year = year;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Year: " + year);
        System.out.println("---------------------------");
    }
}

// Faculty Class
class Faculty {
    int id;
    String name;
    String subject;

    Faculty(int id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }

    void display() {
        System.out.println("Faculty ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
        System.out.println("---------------------------");
    }
}

// Main Class
 class CampusManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Faculty> facultyList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== CAMPUS MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Faculty");
            System.out.println("3. View All Students");
            System.out.println("4. View All Faculty");
            System.out.println("5. Search Student by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addFaculty();
                    break;
                case 3:
                    viewStudents();
                    break;
                case 4:
                    viewFaculty();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 6:
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        students.add(new Student(id, name, dept, year));
        System.out.println("Student added successfully.");
    }

    static void addFaculty() {
        System.out.print("Enter Faculty ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        facultyList.add(new Faculty(id, name, subject));
        System.out.println("Faculty added successfully.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                s.display();
            }
        }
    }

    static void viewFaculty() {
        if (facultyList.isEmpty()) {
            System.out.println("No faculty found.");
        } else {
            for (Faculty f : facultyList) {
                f.display();
            }
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found.");
    }
}