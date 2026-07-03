package packagemaker;
import java.util.Scanner;
import packagemaker.File1;

public class File2 {
    public void checkArmstrong() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check it is armstrong or not : ");
        int n = sc.nextInt();
        File1 f1 = new File1();

        int count = 0;
        int temp = n;
        while (n > 0) {
            count++;
            n = n / 10;
        }

        n = temp;

        int ans = 0;
        while (n > 0) {
            int ld = n % 10;
            ans += f1.exponents(ld, count);
            n = n / 10;
        }

        if (temp == ans) {
            System.out.println("This is armstrong number");
        } else {
            System.out.println("This is not armstrong number");
        }

    }
}


/* 
# Java Package Practice Question — Garden Management System

## Question

Create a Java program using **packages** for a simple **Garden Management System**.

---

## Requirements

### 1. Create a package named:

```java
garden
```

---

### 2. Inside the package create a class:

```java
Plant
```

---

### 3. Add the following data members:

```java
plantName
plantType
plantHeight
```

---

### 4. Create a method:

```java
displayPlant()
```

This method should display:

* Plant Name
* Plant Type
* Plant Height

---

### 5. Create another class:

```java
GardenMain
```
This class should:

* Import the package
* Create object of `Plant`
* Assign values
* Call `displayPlant()` method
---

## Sample Output

```
Plant Name : Rose
Plant Type : Flower
Plant Height : 2 Feet
```
---
*/