import java.util.Scanner;

class AreaCalculator {

    // Method to find area of circle
    double area(double radius) {
        return 3.14159 * radius * radius;
    }

    // Method to find area of rectangle
    double area(double length, double breadth) {
        return length * breadth;
    }

    // Method to find area of triangle
    double area(double base, double height, boolean isTriangle) {
        return 0.5 * base * height;
    }
}

public class MethodOverloadingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AreaCalculator calc = new AreaCalculator();

        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();
        System.out.println("Area of Circle: " + calc.area(r));

        System.out.print("\nEnter length and breadth of rectangle: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("Area of Rectangle: " + calc.area(l, b));

        System.out.print("\nEnter base and height of triangle: ");
        double base = sc.nextDouble();
        double height = sc.nextDouble();
        System.out.println("Area of Triangle: " + calc.area(base, height, true));

        sc.close();
    }
}
