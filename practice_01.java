
// Write a java method to print multiplication table of a number n.

import java.util.Scanner;

public class practice_01 {
   static void logic (int x){
       int z;
       for (int i = 1; i <= 10; i++) {
           z = x * i;
           System.out.println( x + " x " + i + " = " + z);
       }

    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n;

        System.out.print("Enter number : ");
        n = scan.nextInt();

        System.out.println("Table of " + n +  " :--- " );
        logic(n);
    }
}


