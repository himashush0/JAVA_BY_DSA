public class method_overloading_2 {
    static void foo() {
        System.out.println("Hello everyone 😊😊😊");
    }
    static void foo(int a){
        System.out.println("Hello everyone "+ a + " Friends!");
    }
    static void foo(int a , int b){    /* a and b is parameter */
        System.out.println("hello everyone " + a + b + " friends");
    }

    public static void main(String[] args) {
        foo();
        foo(500);
        foo(522,865);  /* Arguments are actual values */

    }
}
