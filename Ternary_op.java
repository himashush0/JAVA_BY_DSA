import java.util.Scanner;

public class Ternary_op {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a,b;
        System.out.print("Enter 1st no : ");
        a = sc.nextInt();
        System.out.print("Enter 2nd no : ");
        b = sc.nextInt();
        String check = (a>b) ? "A is greater than B" : "B is greater than A";
        System.out.println(check);
    }
}
