class ThreadClass extends Thread {

    ThreadClass(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread Name : " + getName() + " -> " + i);

            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

public class Thread2 {
    public static void main(String[] args) {
        ThreadClass t1 = new ThreadClass("Player");
        ThreadClass t2 = new ThreadClass("Enemy");

        t1.start();
        t2.start();
    }
}
