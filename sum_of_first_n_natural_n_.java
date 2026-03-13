import java.util.Scanner;

public class sum_of_first_n_natural_n_ {
    static void sum(int n){
            int z;
            z = (n*(n+1))/2;                   /* Formula of sum 'n' natural no */
            System.out.println(z);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x ;
        System.out.print("Enter number :: " );
        x = scan.nextInt();

        System.out.print("Sum of first " + x + " natural no :: ");
        sum(x);
    }
}
