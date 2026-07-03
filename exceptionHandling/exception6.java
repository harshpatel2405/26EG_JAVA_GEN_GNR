public class exception6 {
     public static void main(String[] args) {
        int a = 10;
        int b = 12;

        try {
            if (b == 12) {
                try
                {
                    if(a == 10)
                        throw new ArithmeticException("Value of a should be 10");
                }catch(ArithmeticException e)
                {
                    System.out.println(e.getMessage());   
                }finally{
                    System.out.println("This is finally in nested part");
                }
                System.out.println("Division of a / b : " + (a / b));
                throw new ArithmeticException("Division by zero not possible");
            }
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception : " + e.getMessage());
        }
    }
}

/*
* Create a Java program for a Secure Login System using * Exception Handling.
* 
* Requirements:
* 
* 1. Ask user for:
*    - Username
*    - Password
*    - OTP
* 
* 2. Store original credentials inside program:
*    Username = admin
*    Password = Admin123
*    OTP = 1234
* 
* 3. Create custom exceptions for:
*    - Invalid Username
*    - Wrong Password
*    - Invalid OTP
*    - Account Locked
* 
* 4. Functional Requirements:
*    - If username is wrong -> throw custom exception
*    - If password is wrong -> throw custom exception
*    - If OTP is wrong -> throw custom exception
*    - After 3 failed attempts account should lock
*    - Display proper error messages
*    - Display "Login Successful" on correct login
* 
* 5. Exception Handling Concepts To Use:
*    - try
*    - catch
*    - finally
*    - throw
*    - throws
*    - Multiple catch blocks
*    - Custom exceptions
* 
* 6. Additional Requirements:
*    - Use separate login method
*    - Use Scanner for input
*    - Close scanner inside finally block
*    - Handle unexpected errors using generic Exception
* 
* Expected Output Example:
* 
* ===== LOGIN SYSTEM =====
* 
* Enter Username : admin
* Enter Password : Admin123
* Enter OTP : 1234
* 
* Login Successful!

*/