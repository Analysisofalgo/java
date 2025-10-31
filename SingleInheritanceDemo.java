import java.util.Scanner;

// Parent class
class Person {
    String name;
    int age;

    void inputDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter age: ");
        age = sc.nextInt();
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Child class inheriting from Person
class Student extends Person {
    int rollNo;
    String course;

    void inputStudentDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter roll number: ");
        rollNo = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter course: ");
        course = sc.nextLine();
    }

    void displayStudentDetails() {
        displayDetails();
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Course: " + course);
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Student s = new Student();

        System.out.println("Enter Person Details:");
        s.inputDetails();

        System.out.println("\nEnter Student Details:");
        s.inputStudentDetails();

        System.out.println("\n--- Displaying Student Information ---");
        s.displayStudentDetails();
    }
}
