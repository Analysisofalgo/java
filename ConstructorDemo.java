import java.util.Scanner;

class Student {
    String name;
    int age;

    // Default Constructor
    Student() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized Constructor
    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Using Default Constructor
        Student s1 = new Student();
        System.out.println("Default Constructor Output:");
        s1.display();

        // Using Parameterized Constructor
        System.out.print("\nEnter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        Student s2 = new Student(name, age);
        System.out.println("\nParameterized Constructor Output:");
        s2.display();

        sc.close();
    }
}