public class repeat_recursion {
    static void count(int n){
        if(n == 0){
            return;
        }
//        System.out.print("4 ");
        System.out.print("2 ");
        count (n-1);
    }

    public static void main(String[] args) {
        int times = 10;
        System.out.print("Repeat of number :: " );
        count(times);
    }
}
