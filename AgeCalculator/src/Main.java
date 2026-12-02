
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your day of birth: ");
        int day = input.nextInt();

        System.out.print("Enter your month of birth: ");
        int month = input.nextInt();

        System.out.print("Enter your year of birth: ");
        int year = input.nextInt();

        // Class instantiation
        Person person1 = new Person(day, month, year);

        // Display age
        System.out.println("Your age is: " + person1.calculateAge() + " years old.");

        input.close();
    }
}
