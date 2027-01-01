import java.util.Scanner;

public class MarksCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] subjects = {"English", "Maths", "Science", "Computer"};
        int[] marks = new int[subjects.length];

        System.out.print("Student name: ");
        String name = input.nextLine();

        for (int i = 0; i < subjects.length; i++) {
            marks[i] = readMarks(input, subjects[i]);
        }

        double average = average(marks);
        System.out.println();
        System.out.println("Report for " + name);
        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
        System.out.printf("Average: %.1f%n", average);
        System.out.println("Grade: " + grade(average));
    }

    static int readMarks(Scanner input, String subject) {
        System.out.print(subject + " (0 to 100): ");
        int marks = input.nextInt();
        while (marks < 0 || marks > 100) {
            System.out.print("Enter a number from 0 to 100: ");
            marks = input.nextInt();
        }
        return marks;
    }

    static double average(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.length;
    }

    static String grade(double average) {
        if (average >= 80) {
            return "A";
        } else if (average >= 60) {
            return "B";
        } else if (average >= 35) {
            return "C";
        }
        return "Needs practice";
    }
}
