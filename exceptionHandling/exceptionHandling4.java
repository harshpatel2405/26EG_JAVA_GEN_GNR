import java.util.Scanner;

class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}

public class exceptionHandling4 {
    static void checkAge(int age) {
        try {
            if (age < 18)
                throw new MyException("Age should be greater than 18");

            System.out.println("Access Granted");
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        checkAge(age);
    }
}
