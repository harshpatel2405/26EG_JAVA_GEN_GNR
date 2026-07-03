/*
Q7. Complex Class
 Create a class Complex with:
 - int real
 - int imaginary

 real + imaginary i
 7 + 5i

 Required Methods:
 - setters 

 - Complex add(Complex c)
 - Complex subtract(Complex c)
 - void display()

 Rules:
 - Return new object for operations
*/

class Complex {
    int real;
    int imaginary;

    Complex(int real, int imaginary) {
        this.real = real; // * this refers to current object of the class
        this.imaginary = imaginary;
    }

    Complex add(Complex c) {
        Complex c1 = c;
        c1.real = real + c.real;
        c1.imaginary = imaginary + c.imaginary;
        return c1;
    }

    Complex subtract(Complex c) {
        Complex c1 = c;
        c1.real = real - c.real;
        c1.imaginary = imaginary - c.imaginary;
        return c1;
    }

    void display() {
        System.out.println(real + " + " + imaginary + "i");
    }
}

public class Class_Object_1 {
    public static void main(String[] args) {
        Complex c1 = new Complex(10, 4);
        Complex c2 = new Complex(6, 8);

        c1.display();
        c2.display();

        Complex c3 = c1.add(c2);
        c3.display();

        Complex c4 = c1.subtract(c2);
        c4.display();
    }
}
