
    import java.util.ArrayList;
import java.util.Scanner;

// Student class definition
class Student {
    int id;
    String name;
    String grade;

    // Constructor
    public Student(int id, String name, String grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    // toString method for display
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}

public class StudentManagementSystem {

    // ArrayList to store students
    static ArrayList<Student> students = new ArrayList<>();

    // Method to add a new student
    public static void addStudent(int id, String name, String grade) {
        Student student = new Student(id, name, grade);
        students.add(student);
        System.out.println("Student added successfully.");
    }

    // Method to remove a student by ID
    public static void removeStudent(int id) {
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.remove(i);
                found = true;
                System.out.println("Student removed successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    // Method to display all students
    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            System.out.println("List of Students:");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // Main method with menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student by ID");
            System.out.println("3. Display Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    addStudent(id, name, grade);
                    break;
                    
                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    removeStudent(removeId);
                    break;
                    
                case 3:
                    displayStudents();
                    break;
                    
                case 4:
                    System.out.println("Exiting...");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}

