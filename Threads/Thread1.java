class MyThread extends Thread {
    public void run() {
        System.out.println("Thread Name myThread Class : " + getName());
        System.out.println("Thread Class Called..");
    }
}

public class Thread1 {
    public static void main(String[] args) {
        System.out.println("Thread Name inside main function: " + Thread.currentThread().getName());
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        // t1.run();
        t1.start();
        t2.start();
    }
}
