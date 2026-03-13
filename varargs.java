public class varargs {
//    static int sum(int a , int b){
//        return a+b;
//    }
//    static int sum(int a , int b,int c){
//        return a+b+c;
//    }
//    static int sum(int a , int b, int c ,int d){
//        return a+b+c+d;
//    }

    static int sum(int ...arr){
        int result = 0;
        for (int a: arr) {
            result += a;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("The sum of nothing = " + sum ());
        System.out.println("the sum of 4 and 5   = " + sum(4,5));
        System.out.println("the sum of 4 , 5 , 7  = " + sum(4,5,7));
        System.out.println("the sum of 4 ,5,7,9  = " + sum(4,5,7,9));
    }
}
