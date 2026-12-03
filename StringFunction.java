import java.util.Scanner;

public class StringFunction {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
 
        System.out.println("Length: " + str.length());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Character at index 1: " + str.charAt(1));
        System.out.println("Substring: " + str.substring(1));
        System.out.println("Replace: " + str.replace('a', 'e'));
        System.out.println("Contains Java: " + str.contains("Java"));
        System.out.println("Starts with A: " + str.startsWith("A"));
        System.out.println("Ends with a: " + str.endsWith("a"));
        System.out.println("Trim: " + str.trim());
 
        sc.close();
    }
}
