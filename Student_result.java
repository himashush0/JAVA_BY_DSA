
import java.util.Scanner;

public class Student_result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float hindi , english , math , science , computer , total ;

        System.out.print("Enter marks you obtain in Hindi : ");
        hindi = sc.nextFloat();
        System.out.print("Enter marks you obtain in English : ");
        english = sc.nextFloat();
        System.out.print("Enter marks you obtain in Math : ");
        math = sc.nextFloat();
        System.out.print("Enter marks you obtain in Science : ");
        science = sc.nextFloat();
        System.out.print("Enter marks you obtain in Computer : ");
        computer = sc.nextFloat();
        
        total = hindi + english + math + science + computer;

        if(total <= 500 && total >= 200){
            System.out.println("Congralutation ! You are passed ");
        }
        else {
            System.out.print("Better luck next time :: ");
        }
    }
}
