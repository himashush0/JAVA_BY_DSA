class Animal {
    void cat () {
        System.out.println("Cat Sound is meow");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog sound is bark ");
    }
}

public class animals {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.bark();
        d1.cat();
    }
}
