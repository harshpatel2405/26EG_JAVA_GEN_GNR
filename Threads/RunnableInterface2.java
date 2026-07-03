class NumberCount implements Runnable {
    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println("Thread name : " + Thread.currentThread().getName() + " -> " + i);

            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

public class RunnableInterface2 {
    public static void main(String[] args) {
        NumberCount nc = new NumberCount();

        Thread t1 = new Thread(nc , "Player-1");
        Thread t2 = new Thread(nc , "Player-2");

        t1.start();
        t2.start();
    }
}
