interface Animal {
    // prototype - public
    void sound();
}

class Dog implements Animal {
    // default - class , package
    public void sound() {
        System.out.println("Dog Barks");
    }
}

public class multiple1 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
