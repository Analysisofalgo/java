import java.util.Scanner;

// Interface
interface Shape {
    void calculateArea();
}

// Abstract class
abstract class DisplayShape {
    abstract void display();
}

// Concrete class implementing interface and extending abstract class
class Circle extends DisplayShape implements Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    public void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    void display() {
        System.out.println("This is a Circle.");
    }
}

public class AbstractInterfaceDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();

        Circle c = new Circle(r);
        c.display();
        c.calculateArea();

        sc.close();
    }
}
