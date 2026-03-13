import java.util.Scanner;
// ================Star pattern =========================
public class star_pattern {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no : ");
        n = sc.nextInt();
//
//==============box printing ===================
//
//        for(int i = 0; i<=n; i++){
//            for(int j = 0; j<=n; j++) {
//                System.out.print(" * ");
//            }
//            System.out.println(" * ");
//        }
//
//================== cross printing =====================
//        for (int i = 0; i < n; i++){
//            for (int j = 0; j < n; j++){
//                if(i == j || (i+j == n - 1)){
//                    System.out.print("*");
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//
//            System.out.println();
//        }


//=============== pyramid printing =================
        for(int i = 0; i<=n; i++){
//            for(int j = 0; j<=n; j++){
                System.out.print("*");
//            }
        }

    }
}
