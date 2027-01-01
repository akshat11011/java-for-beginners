import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Question[] questions = {
            new Question("Which type stores whole numbers?",
                    new String[] {"String", "int", "boolean"}, 2),
            new Question("What is the first index of an array?",
                    new String[] {"0", "1", "-1"}, 1),
            new Question("Which word creates an object?",
                    new String[] {"make", "void", "new"}, 3)
        };

        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            System.out.println("Question " + (i + 1) + " of " + questions.length);
            questions[i].print();

            int answer = readAnswer(input, questions[i].countOptions());
            if (questions[i].isCorrect(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("The answer was: " + questions[i].correctText());
            }
            System.out.println();
        }
        System.out.println("Score: " + score + " out of " + questions.length);
    }

    // Keeps asking until the player types a number from 1 to max
    static int readAnswer(Scanner input, int max) {
        while (true) {
            System.out.print("Your answer (1 to " + max + "): ");
            if (input.hasNextInt()) {
                int answer = input.nextInt();
                if (answer >= 1 && answer <= max) {
                    return answer;
                }
            } else {
                input.next(); // throw away text that is not a number
            }
            System.out.println("Please choose one of the numbers.");
        }
    }
}

class Question {
    private String text;
    private String[] options;
    private int correct; // 1 for the first option

    Question(String text, String[] options, int correct) {
        this.text = text;
        this.options = options;
        this.correct = correct;
    }

    void print() {
        System.out.println(text);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
    }

    boolean isCorrect(int answer) {
        return answer == correct;
    }

    String correctText() {
        return options[correct - 1];
    }

    int countOptions() {
        return options.length;
    }
}
