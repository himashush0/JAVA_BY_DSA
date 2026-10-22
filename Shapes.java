class Shape{
    void Display(){
        System.out.println("Area of following shapes : ");
    }
}
class Circle extends Shape{
    Double radius;
    Circle(Double radius){
        this.radius = radius;
    }
    void area(){
        Display();
        System.out.println("Area of Circle : " + Math.PI * radius * radius);
    }
}
class Rectangle extends Shape{
    int l , b ;
    Rectangle(int l , int b){
        this.l = l;
        this.b = b;

    }
    void area (){
        Display();
        System.out.println("Area of Rectangle : " + l * b);
    }
}
public class Shapes {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(7 , 5);
        Circle c = new Circle(7.0);

        r.area();
        c.area();
    }
}
