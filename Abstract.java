// final -- it can not be updated
interface Vehicle {

    void drive();
}

interface Engine {

    void startEngine();
}

class Car implements Vehicle, Engine {
    public void drive() {
        System.out.println("Car is being driven. ");
    }

    public void startEngine() {
        System.out.println("Engine Started");
    }

    void display() {
        drive();

        startEngine();
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Car c = new Car();
        c.display();
    }
}
