import java.util.Arrays;

public class BubbleSort {
    static void sort(int[] a) {
        for (int end = a.length - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                }
            }
            // the largest remaining value is now at index "end"
        }
    }

    public static void main(String[] args) {
        int[] numbers = {42, 7, 19, 3, 25};
        sort(numbers);
        System.out.println(Arrays.toString(numbers));
    }
}
