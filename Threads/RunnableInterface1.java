class Demo implements Runnable {
    public void run()
    {
        System.out.println("Thread Name : " + Thread.currentThread().getName());
    }
}

public class RunnableInterface1 {
    public static void main(String[] args) {
        Demo d = new Demo();

        Thread t1 = new Thread(d);
        Thread t2 = new Thread(d);

        t1.start();
        t2.start();

    }
}