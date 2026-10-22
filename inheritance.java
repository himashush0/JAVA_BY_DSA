class Student{
    int rollno = 24318120;
    String name = "Himanshu kumar";
    void std(){
        System.out.println("Roll no : " + rollno);
        System.out.println("Student Name : " + name);
    }
}
class Result extends Student{
    int  sum , per , english = 95 , hindi = 75 , computer = 95;
    void mrk(){
        sum = english + hindi + computer;
        per = sum/3;
        System.out.println("Total marks : " + sum);
        System.out.println("Percentage : " + per);
    }
}


public class inheritance {
    public static void main(String[] args) {
        Result r1 = new Result();
        r1.std();
        r1.mrk();
    }
}
