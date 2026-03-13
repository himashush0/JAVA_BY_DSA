import java.util.Scanner;

public class string {
    public static void main(String[] args) {
        string str;
        int n;
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your name : ");
        String name = scan.nextLine();
    
        System.out.print("Roll no : ");
        int no = scan.nextInt();

        // =================== 1st method==========

        // System.out.print("Your name is : ");
        // System.out.print(name);
        // System.out.println();
        // System.out.print("Your roll no : ");
        // System.out.println(no);

        // -=====================2nd method ========

        // System.out.println("your name :" + name);
        // System.out.println("Roll no : " + no);

        // =================== 3rd method==========

        System.out.println("Your name : " + name + "\nyour roll no : " + no);

    }
}
