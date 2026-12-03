import java.util.Scanner;
 
class Student {
    int rollNo;
    String name;
 
    void getDetails(Scanner sc) {
        System.out.print("Enter roll number: ");
        rollNo = sc.nextInt();
        sc.nextLine();
 
        System.out.print("Enter name: ");
        name = sc.nextLine();
    }
 
    void displayDetails() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
    }
}
 
public class Student_Details {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[5];
 
        for (int i = 0; i < 5; i++) {
            students[i] = new Student();
            System.out.println("Enter details of student " + (i + 1));
            students[i].getDetails(sc);
        }
 
        System.out.println("Student Details");
 
        for (int i = 0; i < 5; i++) {
            students[i].displayDetails();
        }
 
        sc.close();
    }
}
