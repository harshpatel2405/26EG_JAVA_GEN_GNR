public class Calculator {
    public static void main(String args[]) {
        Calculator obj = new Calculator();
        System.err.println("Hello main");
        main(2, 3);
        obj.main(3.4f);
        main('A');
        Calculator.main(true);
    }

    public static void main(int a, int b) {
        System.out.println("Hello main in method");
    }

    public void main(float r) {
        System.out.println("Hello main float");
    }

    public static void main(char ch) {
        System.out.println("Character Method");
    }

    public static void main(boolean b) {
        System.out.println("Boolean Method");
    }

}