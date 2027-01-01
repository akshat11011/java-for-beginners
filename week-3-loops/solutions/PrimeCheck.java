import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number: ");
        int number = input.nextInt();

        boolean isPrime = number > 1; // 0 and 1 are not prime
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break; // one divisor is enough
            }
        }

        if (isPrime) {
            System.out.println(number + " is prime");
        } else {
            System.out.println(number + " is not prime");
        }
    }
}
