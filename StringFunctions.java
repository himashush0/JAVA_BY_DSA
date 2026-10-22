// import java.util.ArrayList;
// import java.util.Scanner;

// // Model class: holds the details of one student
// class Student {
//     private int rollNo;
//     private String name;
//     private String course;
//     private double marks;

//     public Student(int rollNo, String name, String course, double marks) {
//         this.rollNo = rollNo;
//         this.name = name;
//         this.course = course;
//         this.marks = marks;
//     }

//     public int getRollNo(){
//          return rollNo; 
//         }
//     public String getName()   { 
//         return name; 
//     }
//     public String getCourse() { 
//         return course; 
//     }
//     public double getMarks()  {
//          return marks; 
//         }

//     public void setName(String name)     { 
//         this.name = name; 
//     }
//     public void setCourse(String course) { 
//         this.course = course;
//      }
//     public void setMarks(double marks)   { 
//         this.marks = marks;
//      }

//     public void print() {
//         System.out.printf("%-8d %-20s %-15s %-8.2f%n", rollNo, name, course, marks);
//     }
// }

// public class StudentManagement {

//     static ArrayList<Student> students = new ArrayList<>();
//     static Scanner sc = new Scanner(System.in);

//     // ---------- Helper input methods ----------
//     static int readInt(String msg) {
//         while (true) {
//             System.out.print(msg);
//             try {
//                 return Integer.parseInt(sc.nextLine().trim());
//             } catch (NumberFormatException e) {
//                 System.out.println("Invalid number. Try again.");
//             }
//         }
//     }

//     static double readDouble(String msg) {
//         while (true) {
//             System.out.print(msg);
//             try {
//                 return Double.parseDouble(sc.nextLine().trim());
//             } catch (NumberFormatException e) {
//                 System.out.println("Invalid number. Try again.");
//             }
//         }
//     }

//     static String readString(String msg) {
//         System.out.print(msg);
//         return sc.nextLine().trim();
//     }

//     // ---------- Find student by roll number ----------
//     static Student findStudent(int rollNo) {
//         for (Student s : students) {
//             if (s.getRollNo() == rollNo) {
//                 return s;
//             }
//         }
//         return null;
//     }

//     // ---------- INSERT ----------
//     static void addStudent() {
//         int rollNo = readInt("Enter Roll No: ");
//         if (findStudent(rollNo) != null) {
//             System.out.println("Student with this roll number already exists!");
//             return;
//         }
//         String name = readString("Enter Name: ");
//         String course = readString("Enter Course: ");
//         double marks = readDouble("Enter Marks: ");

//         students.add(new Student(rollNo, name, course, marks));
//         System.out.println("Student added successfully.");
//     }

//     // ---------- DISPLAY ----------
//     static void displayAll() {
//         if (students.isEmpty()) {
//             System.out.println("No student records found.");
//             return;
//         }
//         System.out.printf("%-8s %-20s %-15s %-8s%n", "RollNo", "Name", "Course", "Marks");
//         System.out.println("-----------------------------------------------------");
//         for (Student s : students) {
//             s.print();
//         }
//     }

//     // ---------- SEARCH ----------
//     static void searchStudent() {
//         int rollNo = readInt("Enter Roll No to search: ");
//         Student s = findStudent(rollNo);
//         if (s == null) {
//             System.out.println("Student not found.");
//         } else {
//             System.out.printf("%-8s %-20s %-15s %-8s%n", "RollNo", "Name", "Course", "Marks");
//             s.print();
//         }
//     }

//     // ---------- UPDATE ----------
//     static void updateStudent() {
//         int rollNo = readInt("Enter Roll No to update: ");
//         Student s = findStudent(rollNo);
//         if (s == null) {
//             System.out.println("Student not found.");
//             return;
//         }
//         s.setName(readString("Enter new Name: "));
//         s.setCourse(readString("Enter new Course: "));
//         s.setMarks(readDouble("Enter new Marks: "));
//         System.out.println("Student updated successfully.");
//     }

//     // ---------- DELETE ----------
//     static void deleteStudent() {
//         int rollNo = readInt("Enter Roll No to delete: ");
//         Student s = findStudent(rollNo);
//         if (s == null) {
//             System.out.println("Student not found.");
//         } else {
//             students.remove(s);
//             System.out.println("Student deleted successfully.");
//         }
//     }

//     // ---------- MENU ----------
//     static void showMenu() {
//         System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
//         System.out.println("1. Add Student");
//         System.out.println("2. Display All Students");
//         System.out.println("3. Search Student");
//         System.out.println("4. Update Student");
//         System.out.println("5. Delete Student");
//         System.out.println("6. Exit");
//     }

//     public static void main(String[] args) {
//         int choice;
//         do {
//             showMenu();
//             choice = readInt("Enter your choice: ");

//             switch (choice) {
//                 case 1: addStudent();    break;
//                 case 2: displayAll();    break;
//                 case 3: searchStudent(); break;
//                 case 4: updateStudent(); break;
//                 case 5: deleteStudent(); break;
//                 case 6: System.out.println("Exiting... Goodbye!"); break;
//                 default: System.out.println("Invalid choice. Please enter 1-6.");
//             }
//         } while (choice != 6);

//         sc.close();
//     }
// }

