import java.util.Scanner;

public class Day2Task {
    public static void main(String[] args) {

        // 1. Variables and Data Types in java
        int age = 21;
        double marks = 78.5;
        char grade = 'A';
        boolean isStudent = true;
        String name = "Himanshu";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Student: " + isStudent);

        // 2. Arithmetic Operators in java
        int a = 17, b = 5;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // 3. Integer Division in java
        System.out.println("7 / 2 = " + (7 / 2));

        // 4. Type Casting
        double number = 82.9;
        int converted = (int) number;

        System.out.println("Original: " + number);
        System.out.println("After Casting: " + converted);

        // 5. Input through user 
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int userAge = sc.nextInt();

        System.out.print("Enter your marks: ");
        double userMarks = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter your name: ");
        String userName = sc.nextLine();

        System.out.println("\n=== Student Details ===");
        System.out.println("Name: " + userName);
        System.out.println("Age: " + userAge);
        System.out.println("Marks: " + userMarks);

        sc.close();
    }
}