class Animal {
    String type;

    Animal(String type) {
        this.type = type;
    }

    void show() {

        System.out.println("Type : " + type);
    }
}

class Dog extends Animal {

    String breed;

    Dog(String breed, String type) {
        super(type);
        this.breed = breed;
    }

    void show() {
        super.show();
        System.out.println("Breed : " + breed);
    }
}

class Puppy extends Dog {

    int age;

    Puppy(int age, String breed, String type) {
        super(breed, type);
        this.age = age;
    }

    void show() {
        super.show();
        System.out.println("Age : " + age);
    }
}

public class mi_2 {
    public static void main(String[] args) {
        Puppy p1 = new Puppy(1, "Labrador", "Animal");
        p1.show();
    }
}
