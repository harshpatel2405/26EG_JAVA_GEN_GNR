class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class methodOverriding {
    public static void main(String[] args) {
        Animal a; // refernce

        a = new Dog(); // child class no object
        a.sound();
    }
}