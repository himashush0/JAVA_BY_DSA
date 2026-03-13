public class average_argument {
    static int avg(int... number){
        int sum = 0;
        for(int element : number){
            sum = sum += element;
        }
        int average = sum/number.length;
        return average;
    }

    public static void main(String[] args) {
        int total = avg(45,87,58,25,69);
        System.out.print("The average of these numbers are :  " + total);
    }
}
