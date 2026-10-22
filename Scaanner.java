import java.util.*;

public class Scaanner{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = sc.nextLine();

        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.startsWith("Hi"));
        System.out.println(name.endsWith("r"));
        System.out.println(name.charAt(2));
        System.out.println(name.replace(name , "Varun"));
        System.out.println(name);
        System.out.println(name.indexOf('s'));
        System.out.println(name.equals("Himanshu"));
        System.out.println(name.indexOf('r', 5));
        System.out.println(name);
        System.out.println(name.lastIndexOf("r"));
        System.out.println(name.substring(9));
        System.out.println(name.compareTo("Himanshu"));

        sc.close();
    }
}