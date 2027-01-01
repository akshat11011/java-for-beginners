public class Discount {
    static double priceAfterDiscount(double price, double percent) {
        return price - price * percent / 100;
    }

    public static void main(String[] args) {
        double bag = priceAfterDiscount(800, 10);
        double shoes = priceAfterDiscount(1200, 25);

        System.out.println("Bag: " + bag);
        System.out.println("Shoes: " + shoes);
        System.out.println("Total: " + (bag + shoes));
    }
}
