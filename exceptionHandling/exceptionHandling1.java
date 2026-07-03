import java.util.InputMismatchException;
import java.util.Scanner;

public class exceptionHandling1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        try {
            System.out.println("Enter value of a and b");
             // * InputMismatchException
             int a = sc.nextInt();
             int b = sc.nextInt(); 
             
             // * ArithemticException
             System.out.println("Division of a/b is " + (a / b));
             
             System.out.println("Enter index you want to access : ");
             int index = sc.nextInt();
             
             // * ArrayIndexOutOfBoundsException
            System.out.println("Element at index " + index + " of arr is " + arr[index]);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException : " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("InputMismatchException : " + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Error Section : " + e);
        }

        System.out.println("General Statement");
    }
} 
