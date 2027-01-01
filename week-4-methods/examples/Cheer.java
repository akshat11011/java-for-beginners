public class Cheer {
    static void cheer(String name, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Well done, " + name + "!");
        }
    }

    public static void main(String[] args) {
        cheer("Asha", 2);
        cheer("Ravi", 3);
    }
}
