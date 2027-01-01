public class HighestMarks {
    public static void main(String[] args) {
        int[] marks = {72, 88, 95, 60, 81};

        int highest = marks[0];
        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }
        System.out.println("Highest: " + highest);
    }
}
