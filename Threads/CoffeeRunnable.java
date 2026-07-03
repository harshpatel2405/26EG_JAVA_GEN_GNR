/*
Question 1 — Basic Understanding
Write a Java program to simulate a coffee machine used by multiple users simultaneously.
Requirements:
Create a class CoffeeMachine
Add a method makeCoffee(String user)
The method should:
Print "Preparing coffee..."
Wait for 1 second using Thread.sleep()
Print "Served"
Only one user should use the coffee machine at a time.
Create a class CoffeeTask
Implement Runnable
Store:
CoffeeMachine object
User name
Override run() method and call makeCoffee().
In main():
Create one shared CoffeeMachine
Create 3 threads for:
User1
User2
User3
Start all threads.
*/

class CoffeeMachine {
    synchronized void makeCoffee(String user) {
        System.out.println("Preparing coffee for " + user);
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Served to " + user+ "\n");
    }
}

class CoffeeTask implements Runnable {
    CoffeeMachine cm;
    String user;

    CoffeeTask(CoffeeMachine c , String user)
    {
        cm = c;
        this.user=user;
    }

    public void run() {
       cm.makeCoffee(user);
    }
}

public class CoffeeRunnable {
    public static void main(String[] args) {
        CoffeeMachine cm = new CoffeeMachine();

        Thread t1 = new Thread(new CoffeeTask(cm, "Ram"));
        Thread t2 = new Thread(new CoffeeTask(cm, "Shyam"));
        Thread t3 = new Thread(new CoffeeTask(cm, "Madhav"));

        t1.start();
        t2.start();
        t3.start();
    }
}   
