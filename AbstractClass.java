// final -- it can not be updated
abstract class Vehicle { // * does not have any object

    abstract void drive(); // * CPP - pure virtual method
}

class Car extends Vehicle {

    public void drive() {
        System.out.println("Car is being driven. ");
    }

    void display() {
        drive();
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Vehicle v; // * no memory allocation

        v = new Car();
        v.drive();
    }
}
