/*
#  Question: Bank Account System using Multithreading and OOP

Design and implement a Java program to simulate a **Bank Account system** using **multithreading and object-oriented concepts**.

---

## 🔷 Requirements:

1. Create a class `BankAccount` with:

   * A private data member `balance`
   * A constructor to initialize balance
   * A method `withdraw(String user, int amount)` to withdraw money

---

2. The `withdraw()` method must:

   * Display which user is trying to withdraw money
   * Check if sufficient balance is available
   * Deduct the amount if possible
   * Display updated balance
   * Otherwise, display an "insufficient balance" message
   * Simulate processing delay using `Thread.sleep()`

---

3. Ensure that:

   * The `withdraw()` method is **thread-safe** using `synchronized`

---

4. Create another class `UserThread` that:

   * Extends the `Thread` class
   * Contains:

     * Reference to `BankAccount`
     * Withdrawal amount
   * Overrides the `run()` method to call `withdraw()`

---

5. In the `main` method:

   * Create one shared `BankAccount` object with initial balance ₹1000
   * Create at least **two user threads** attempting to withdraw money
   * Start both threads simultaneously

---

## 🔷 Expected Concepts to be Used:

* Class and Object
* Encapsulation
* Constructor
* Multithreading using `Thread` class
* Method overriding
* Synchronization (`synchronized`)

---

## 🔷 Output Behavior:

* Both threads should attempt withdrawal
* Only one thread should access the account at a time
* Balance should never become negative

---

## 🔥 Bonus (Optional):

* Add a `deposit()` method
* Create more than 2 threads
* Display thread names using `getName()`

*/

class BankAccount {
    private int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    synchronized void withdraw(String user, int amount) {
        System.out.println(user + " is trying to withdraw money.....");
        if (amount <= balance) {
            System.out.println("Processing..........");

            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }

            balance -= amount;
            System.out.println(amount + " withdrawn successfully by " + user + "\t Current Balance : " + balance);
        } else {
            System.out.println("Insufficieny Balance");
        }
    }
}

class UserThread extends Thread {
    BankAccount bank;
    int amount;

    UserThread(BankAccount bank, int amount, String name) {
        super(name);
        this.bank = bank;
        this.amount = amount;
    }

    public void run() {
        bank.withdraw(getName(), amount);
    }
}

public class BankAccountThread {
    public static void main(String[] args) {
        BankAccount bank = new BankAccount(10000);

        UserThread t1 = new UserThread(bank, 500, "Ram");
        UserThread t2 = new UserThread(bank, 970, "Shyam");

        t1.start();
        t2.start();
    }
}