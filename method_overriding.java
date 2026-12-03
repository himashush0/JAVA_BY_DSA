class Animal{
    void sound(){
        System.out.println("Animal sound :: ");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog is bark");
    }
}

class cat extends Animal{
    @Override 
    void sound(){
        System.out.println("hello");
    }
}

public class method_overriding{
    public static void main(String[] args) {
        Dog d = new Dog();
        cat c = new cat();
        c.sound();
        d.sound();
        
    }
}