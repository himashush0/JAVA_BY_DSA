//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello world");
//    }
//}

import java.util.Scanner;

//============================ Program to Swap Two Numbers Without Using third variable ============
public class Main {
    public static void main(String[] args) {
        int a,b;
        Scanner sc =new Scanner(System.in) ;
        System.out.print("Enter value of a : ");
        a = sc.nextInt();
        System.out.print("Enter value of b : ");
        b = sc.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("Reversed value of a : " + a);
        System.out.println("Reversed value of b : " + b);
    }
}