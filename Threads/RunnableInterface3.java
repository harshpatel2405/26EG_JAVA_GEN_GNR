/*
Q. Write a Java program using Runnable Interface to simulate a Weather Reporting System.

Requirements:
1. Create a class WeatherStation containing:
   - String city
   - static variable totalReports
   - synchronized method reportWeather(String city)
   - method settotalReports()
   - static method displayWeatherStation()

2. Create a class WeatherTask that implements Runnable:
   - Accept city name and WeatherStation object using constructor
   - Increment totalReports using settotalReports()
   - In run():
       * call   ther()
       * pause thread using Thread.sleep()
       * display current thread name

3. In main():
   - Create one WeatherStation object
   - Create 3 threads for different cities:
       * Ahmedabad
       * Mumbai
       * Gandhinagar
   - Start all threads
   - Use join() for synchronization
   - Display total weather reports at the end

Expected Concepts:
- Runnable Interface
- Threads
- Synchronization
- Static Members
- Thread.sleep()
- join()


*/
class WeatherStation {
    String city;
    static int totalReports;

    synchronized void reportWeather(String city) {
        System.out.println("City : " + city);
        System.out.println("Temperature : " + 50);
    }

    void settotalReports() {
        totalReports++;
    }

    static int displayWeatherStation() {
        return totalReports;
    }
}

class WeatherTask implements Runnable {
    WeatherStation w;
    String city;

    WeatherTask(String city, WeatherStation w) {
        this.w = w;
        this.city = city;
        w.settotalReports();
    }

    public void run() {
        w.reportWeather(city);
        try {
            Thread.sleep(500);
            System.out.println("Thread Name : " + Thread.currentThread().getName());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class RunnableInterface3 {
    public static void main(String[] args) {
        WeatherStation w = new WeatherStation();

        Thread t1 = new Thread(new WeatherTask("Ahmedabad", w), "City1");
        Thread t2 = new Thread(new WeatherTask("Mumbai", w), "City2");
        Thread t3 = new Thread(new WeatherTask("Gandhinagar", w), "City3");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Total Reports : " + WeatherStation.displayWeatherStation());
    }
}

// * t1 , t2 , main