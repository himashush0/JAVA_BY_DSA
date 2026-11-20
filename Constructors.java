// ==================================================================|
// ================== Parameterized Constructor =====================|
// ==================================================================|
class Student{
    int roll_no;
    String name;

    Student(int roll_no , String name) {
        this.roll_no = roll_no;
        this.name = name;
    }

    void display(){
        System.out.println("Name of Student : " + name);
        System.out.println("Roll no : " + roll_no);
    }
}

public class Constructors {
    public static void main(String[] args) {
        Student s = new Student(24318120, "Himanshu");
        s.display();
    }
}

// ==================================================================|
// ================== NON - Parameterized Constructor ===============|
// ==================================================================|


// class Student{
//     int roll_no = 24318120;
//     String name = "Himanshu";

// }

// public class Constructors {
//     public static void main(String[] args) {
//         Student s = new Student();
//         System.out.println("Roll no : " + s.roll_no);
//         System.out.println( "Name of Student : " + s.name);
//     }
// }

// ==================================================================|
// ====================== Copy Constructor ==========================|
// ==================================================================|

// class Student{
//     int roll_no;
//     String name;

//     Student(int roll_no , String name) {
//         this.roll_no = roll_no;
//         this.name = name;
//     }
//     Student(Student s){
//         this.roll_no = s.roll_no;
//         this.name = s.name;
//     }

//     void display(){
//         System.out.println("Name of Student : " + name);
//         System.out.println("Roll no : " + roll_no);
//     }
// }

// public class Constructors {
//     public static void main(String[] args) {
//         System.out.println("main object");
//         Student s1 = new Student(24318120, "Himanshu");
//         s1.display();
//         System.out.println();
//         System.out.println("copy of object");
//         Student s2 = new Student (s1);
//         s2.display();
//     }
// }

// ==================================================================|
// ====================== Private Constructor =======================|
// ==================================================================|

// class Student{
//     int roll_no;
//     String name;

//     Student(int roll_no , String name) {
//         this.roll_no = roll_no;
//         this.name = name;
//     }
//     Student(Student s){
//         this.roll_no = s.roll_no;
//         this.name = s.name;
//     }

//     void display(){
//         System.out.println("Name of Student : " + name);
//         System.out.println("Roll no : " + roll_no);
//     }
// }

// public class Constructors {
//     public static void main(String[] args) {
//         System.out.println("main object");
//         Student s1 = new Student(24318120, "Himanshu");
//         s1.display();
//         System.out.println();
//         System.out.println("copy of object");
//         Student s2 = new Student (s1);
//         s2.display();
//     }
// }
