class Animal {
    void sound() {
        System.out.println("Animal Makes Sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog can bark..");
    }
}

public class si_1 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.bark();
    }
}
