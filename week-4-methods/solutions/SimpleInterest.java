public class SimpleInterest {
    static double simpleInterest(double principal, double rate, double years) {
        return principal * rate * years / 100;
    }

    public static void main(String[] args) {
        System.out.println("Interest: " + simpleInterest(5000, 6, 2));
    }
}
