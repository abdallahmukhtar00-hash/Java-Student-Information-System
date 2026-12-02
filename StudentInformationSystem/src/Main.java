
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Creating an ArrayList to store student objects
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:
                    addStudent(students, input);
                    break;

                case 2:
                    displayStudents(students);
                    break;

                case 3:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        input.close();
    }

    // Method to register a student
    public static void addStudent(ArrayList<Student> students,
                                  Scanner input) {

        System.out.println("\n--- REGISTER NEW STUDENT ---");

        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        System.out.print("Enter Full Name: ");
        String name = input.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(input.nextLine());

        System.out.print("Enter Gender: ");
        String gender = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = input.nextLine();

        System.out.print("Enter Course of Study: ");
        String course = input.nextLine();

        // Class instantiation
        Student student = new Student(
                id, name, age, gender, email, phone, course
        );

        // Store student object in ArrayList
        students.add(student);

        System.out.println("\nStudent registered successfully!");
    }

    // Method to display all registered students
    public static void displayStudents(ArrayList<Student> students) {

        if (students.isEmpty()) {
            System.out.println("\nNo students registered yet.");
        } else {

            System.out.println("\n===== REGISTERED STUDENTS =====");

            for (Student student : students) {
                student.displayDetails();
            }

            System.out.println("\nTotal Students: " + students.size());
        }
    }
}
