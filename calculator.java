import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a , b ;
        System.out.print("Enter 1st no : ");
        a = scan.nextInt();

        System.out.print("Enter 2nd no : ");
        b = scan.nextInt();

        System.out.println("Enter Operator (+, -, *, /): ");
        char op = scan.next().charAt(0);

        switch (op) {

            case '+' :
            System.out.println(a+b);
            break ;

            case '-' :
            System.out.println(a-b);
            break;

            case '*' :
            System.out.println(a*b);
            break;

            case '/' :
            if(b!=0){
                System.out.println(a/b);
            }
            else{
                System.out.println(":: Division Error -- cause of denominator is 0 ::");
            }
            break;

            default : 
            System.out.println(":: Syntax Error :: ");
        }
    }
}

