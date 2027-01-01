public class Average {
    public static void main(String[] args) {
        int[] marks = {72, 88, 95, 60, 81};

        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        // (double) makes the division keep its decimal part
        double average = (double) total / marks.length;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}
