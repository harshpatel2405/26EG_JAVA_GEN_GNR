/*
Threads -- lightweight part of a program

1. thread class 
2. Runnable interface 
*/
class MyThread extends Thread 
{
    public void run()
    {

    }
}

class myThread2 implements Runnable{
   public void run()
    {

    }
}


public class threads1
{
    public static void main(String[] args) {
        MyThread t1 = new MyThread();

        t1.start();

        Thread t2 = new Thread(new myThread2());
        t2.start();
    }
}


collection -- group of classes and interface 