import java.util.Scanner;

public class AgeCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 18 && age <= 60) {
            System.out.println("Age is between 18 and 60.");
        } else {
            System.out.println("Age is not between 18 and 60.");
        }

        if (age < 18 || age > 60) {
            System.out.println("Not eligible.");
        } else {
            System.out.println("Eligible.");
        }

        boolean isEligible = (age >= 18 && age <= 60);

        if (!isEligible) {
            System.out.println("You are not eligible.");
        } else {
            System.out.println("You are eligible.");
        }

        sc.close();
    }
}
