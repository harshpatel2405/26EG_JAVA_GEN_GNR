import java.util.InputMismatchException;

public class exceptionHandling2 {
    public static void main(String[] args) {
        int a = 10;
        int b = 00;

        try
        {
            System.out.println("Division of a and b is " + (a/b));
        }catch(InputMismatchException e)
        {
            System.out.println(e.getMessage());
        }finally
        {
            System.out.println("This is finally block");
        }
    }
}
