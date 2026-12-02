
public class Student {

    // Student properties
    String studentID;
    String fullName;
    int age;
    String gender;
    String email;
    String phoneNumber;
    String course;

    // Constructor
    public Student(String studentID, String fullName, int age,
                   String gender, String email,
                   String phoneNumber, String course) {

        this.studentID = studentID;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
    }

    // Method 1: Display student information
    public void displayDetails() {

        System.out.println("\n--- STUDENT INFORMATION ---");
        System.out.println("Student ID: " + studentID);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Course: " + course);
    }

    // Method 2: Return student name
    public String getStudentName() {
        return fullName;
    }
}

