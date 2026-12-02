
import java.time.LocalDate;
import java.time.Period;

public class Person {

    int day;
    int month;
    int year;

    // Constructor
    public Person(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Method to calculate age
    public int calculateAge() {
        LocalDate birthDate = LocalDate.of(year, month, day);
        LocalDate today = LocalDate.now();

        return Period.between(birthDate, today).getYears();
    }
}
