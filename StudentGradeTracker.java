import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter student grade: ");
            double grade = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            students.add(new Student(name, grade));

            System.out.print("Add another student? (yes/no): ");
            choice = scanner.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        if (students.isEmpty()) {
            System.out.println("No students entered.");
        } else {
            double sum = 0;
            double highest = students.get(0).grade;
            double lowest = students.get(0).grade;

            for (Student s : students) {
                sum += s.grade;
                if (s.grade > highest) highest = s.grade;
                if (s.grade < lowest) lowest = s.grade;
            }

            System.out.println("\n--- Summary Report ---");
            for (Student s : students) {
                System.out.println(s.name + ": " + s.grade);
            }
            System.out.println("Average: " + (sum / students.size()));
            System.out.println("Highest Score: " + highest);
            System.out.println("Lowest Score: " + lowest);
        }
        scanner.close();
    }
}
