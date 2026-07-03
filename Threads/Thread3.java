/*
Create a Java program where:

Two threads:
EvenThread → prints even numbers from 1 to 20
OddThread → prints odd numbers from 1 to 20
Use Thread.sleep(400)
Show thread name with each output
Both should run simultaneously
*/

class EvenThread extends Thread {

    EvenThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(getName() + " : " + i);

                try {
                    Thread.sleep(500);
                } catch (Exception e) {
                }
            }
        }
    }
}

class OddThread extends Thread {

    OddThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(getName() + " : " + i);

                try {
                    Thread.sleep(500);
                } catch (Exception e) {
                }
            }
        }
    }
}

public class Thread3 {
    public static void main(String[] args) {
        OddThread t1 = new OddThread("Odd");
        EvenThread t2 = new EvenThread("Even");
        System.out.println("Starting With Thread name : " + Thread.currentThread().getName());
    
    
    t1.start();
    t2.start();

    try{
        t1.join();
        t2.join();
    }catch(Exception e){}
    System.out.println("Ending With Thread name : " + Thread.currentThread().getName());
}
}
