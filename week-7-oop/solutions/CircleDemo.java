public class CircleDemo {
    public static void main(String[] args) {
        Circle circle = new Circle(7);
        // %.2f prints two digits after the decimal point
        System.out.printf("Area: %.2f%n", circle.area());
        System.out.printf("Circumference: %.2f%n", circle.circumference());
    }
}

class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}
