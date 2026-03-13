public class method_overloading {
    static void change(int a){
        a = 78;
    }

    static void change2(int [] marks ){
        marks [2] = 55;
    }
//================== Print joke ====================
//    static void telljoke(){
//        System.out.println("Why did the snail paint a giant S on his car? \nSo when he drove by, people could say:" +
//                "\n “Look at that S car go!”");
//    }

    public static void main(String[] args) {
//        telljoke();

        int [] marks = {45, 214, 87, 22, 98};

//========= Case 1 : changing the integer=============
//        int x = 48;
//        change(x);
//        System.out.println("The value of X after running change is = " + x);

//==================Case 2 : Changing th array =================
        change2(marks);
        System.out.println("The value of x after running change is = " + marks[2]);

    }
}
