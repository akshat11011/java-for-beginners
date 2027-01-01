public class Fruits {
    public static void main(String[] args) {
        String[] fruits = {"mango", "banana", "guava"};

        System.out.println("First: " + fruits[0]);
        fruits[1] = "papaya"; // replace a value

        for (int i = 0; i < fruits.length; i++) {
            System.out.println(i + ": " + fruits[i]);
        }
    }
}
