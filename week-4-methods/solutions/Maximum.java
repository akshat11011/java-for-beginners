public class Maximum {
    static int max(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println("Larger of 8 and 3: " + max(8, 3));
        System.out.println("Largest of 8, 3 and 12: " + max(max(8, 3), 12));
    }
}
