//write a program to draw the following pattern ::
        //*
        //* *
        //* * *
        //* * * *
// this is 2nd star pattern question ::
        //* * * *
        //* * *
        //* *
        //*


public class practice_2 {
    static void star (){
//        for(int i = 1; i<=5; i++){
//            for(int j = 1; j<=i; j++){
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }

        for(int i = 5; i >=0; i--){
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        System.out.println("The following pattern is here :: ~ ::");
        star();
    }
}
