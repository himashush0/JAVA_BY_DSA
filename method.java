public class method {
     int logic(int x , int y){
        int z;
        if(x > y){
            z = x + y;
        }
        else {
            z = (x + y)*5;
        }
       return z;
    }
     
    public static void main(String[] args) {

        method obj = new method();
        // c = obj.logic;

        int a = 12;
        int b = 15;
        int c;
        c = obj.logic(a ,b);
        // c = logic(a ,b);

        int a1 = 33;
        int b1 = 32;
        int c1;
        // c1 = logic (a1, b1);
         c1 = obj.logic (a1, b1);

        System.out.println(c);
        System.out.println(c1);
        
    }
}
