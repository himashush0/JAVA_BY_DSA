interface A{
    void show();
}
interface B{
    void display();
}
class C implements A,B{
    public void show(){
        System.out.println("Interface A");
    }
    public void display (){
        System.out.println("Interface B");
    }
}

class D extends C{
    void print(){
        System.out.println("class D");
    }
}

public class hybd {
    public static void main(String[] args) {
        D d1 = new D();
        d1.show();
        d1.display();
        d1.print();
    }
    
}
