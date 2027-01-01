public class LinearSearch {
    static int indexOf(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {12, 7, 30, 5};
        System.out.println("Index of 30: " + indexOf(numbers, 30));
        System.out.println("Index of 99: " + indexOf(numbers, 99));
    }
}
