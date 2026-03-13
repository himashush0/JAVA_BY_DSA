import java.util.Scanner;

public class oddeven {

    static int evenodd(int c){

        int z = (c % 2 == 0) ? 1 : 0;

        // if(z == 1){
        //     System.out.println("The number is even :: ");
        // }
        // else{
        //     System.out.println("The number is odd ::");
        // }

        System.out.print(z == 1 ? "This no is even" : "This no is odd");

        return z;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int  n = scan.nextInt();
        int y;

        oddeven obj = new oddeven();
        y = obj.evenodd(n);
    }
}
