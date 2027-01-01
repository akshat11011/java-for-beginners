import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sentence: ");
        String text = input.nextLine().trim(); // remove spaces at both ends

        if (text.isEmpty()) {
            System.out.println("Words: 0");
            return;
        }

        String[] words = text.split("\\s+"); // split at one or more spaces
        String longest = words[0];
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        System.out.println("Words: " + words.length);
        System.out.println("Longest: " + longest);
    }
}
