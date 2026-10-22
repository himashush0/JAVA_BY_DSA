import java.util.*;

public class control_statment{
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        
//================== Area of rectangle =============================

        // int l,b,Area;


        // System.out.print("Enter Length : ");
        // l = sc.nextInt();
        // System.out.print("Enter Breadth : ");
        // b = sc.nextInt();

        // Area = l * b ;

        // System.out.println("Area of Rectangle : " + Area );

//================== Average of 3 subject marks =============================

        // float hindi,english,computer,avg;

        // System.out.print("Enter the marks you obtain in Hindi : ");
        // hindi = sc.nextFloat();
        // System.out.print("Enter the marks you obtain in English : ");
        // english = sc.nextFloat();
        // System.out.print("Enter the marks you obtain in Computer : ");
        // computer = sc.nextFloat();

        // avg = (hindi + english + computer) / 3;

        // System.out.println("Average of three subject : " + avg);

//================== find odd evven no =====================================

        // int n;
        // System.out.print("Enter no : ");
        // n = sc.nextInt();
        // String check = (n % 2 == 0) ? "Even" : "Odd";
        // System.out.println(check);

//================== Check which no is greater =============================

        // int a,b;
        // System.out.print("Enter 1st no : ");
        // a = sc.nextInt();
        // System.out.print("Enter 2nd no : ");
        // b = sc.nextInt();
        // String check = (a>b) ? "A is greater than B" : "B is greater than A";
        // System.out.println(check);

//================== Student pass result  ===================================
        // float hindi , english , math , science , computer , total ;

        // System.out.print("Enter marks you obtain in Hindi : ");
        // hindi = sc.nextFloat();
        // System.out.print("Enter marks you obtain in English : ");
        // english = sc.nextFloat();
        // System.out.print("Enter marks you obtain in Math : ");
        // math = sc.nextFloat();
        // System.out.print("Enter marks you obtain in Science : ");
        // science = sc.nextFloat();
        // System.out.print("Enter marks you obtain in Computer : ");
        // computer = sc.nextFloat();
        
        // total = hindi + english + math + science + computer;

        // if(total <= 500 && total >= 200){
        //     System.out.println("Congralutation ! You are passed ");
        // }
        // else {
        //     System.out.print("Better luck next time :: ");
        // }

//==================== Find Output =============================

        // int x = 5;
        // int y = x++;
        // System.out.println(x);
        // System.out.println(y);

        // int x = 5;
        // int y = ++x;
        // System.out.println(x);
        // System.out.println(y);

        // System.out.println(10 + 20 + "JAVA");

        // System.out.println("JAVA" + 10 + 20);

//================== Use of logical opreator  ========================

        int age;
        System.out.print("Enter your age");
        age = sc.nextInt();
        if(age >= 18 &&  age <= 60){
            System.out.println("You are elligible to Vote");
        }
        

    }
}