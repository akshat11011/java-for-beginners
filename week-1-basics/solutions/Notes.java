import java.util.Scanner;

public class Notes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Amount in rupees: ");
        int amount = input.nextInt();

        int fiveHundreds = amount / 500;
        amount = amount % 500;
        int hundreds = amount / 100;
        amount = amount % 100;
        int tens = amount / 10;
        amount = amount % 10;

        System.out.println("500 x " + fiveHundreds);
        System.out.println("100 x " + hundreds);
        System.out.println("10 x " + tens);
        System.out.println("Left over: " + amount);
    }
}
