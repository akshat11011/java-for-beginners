public class StringTools {
    public static void main(String[] args) {
        String word = "Keyboard";

        System.out.println("Length: " + word.length());
        System.out.println("First letter: " + word.charAt(0));
        System.out.println("First three: " + word.substring(0, 3));
        System.out.println("Capitals: " + word.toUpperCase());
        System.out.println("Contains board? " + word.contains("board"));
        System.out.println("Equals keyboard? " + word.equals("keyboard"));
    }
}
