public class exceptionHandling3 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {
            if (b == 0) {
                throw new ArithmeticException("Division by zero not possible");
            }
            System.out.println("Division of a / b : " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception : " + e.getMessage());
        }
    }
}
