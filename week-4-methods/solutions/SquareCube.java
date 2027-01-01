public class SquareCube {
    static int square(int n) {
        return n * n;
    }

    static int cube(int n) {
        return n * square(n);
    }

    public static void main(String[] args) {
        System.out.println("Square of 4: " + square(4));
        System.out.println("Cube of 4: " + cube(4));
    }
}
