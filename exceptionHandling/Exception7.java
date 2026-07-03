import java.util.Scanner;

class InvalidUserException extends Exception {
    InvalidUserException(String msg) {
        super(msg);
    }
}

class WrongPasswordException extends Exception {
    WrongPasswordException(String msg) {
        super(msg);
    }
}

class InvalidOtpException extends Exception {
    InvalidOtpException(String msg) {
        super(msg);
    }
}

class AccountLockedException extends Exception {
    AccountLockedException(String msg) {
        super(msg);
    }
}

public class Exception7 {
    static String originalUsername = "admin";
    static String originalPassword = "Admin123";
    static int originalOTP = 1234;
    static int attempts = 0;

    static void login(String un, String pwd, int otp)
            throws InvalidOtpException, InvalidUserException, WrongPasswordException, AccountLockedException {
        if (attempts >= 3) {
            throw new AccountLockedException("Account is temporary locked for 24 hours..Try After 24 hours");
        }
        if (un != originalUsername) {
            attempts++;
            throw new InvalidUserException("Username does not match");
        }
        if (pwd != originalPassword) {
            attempts++;
            throw new WrongPasswordException("Password does not match");
        }
        if (otp != originalOTP) {
            attempts++;
            throw new InvalidOtpException("OTP does not match");
        }

        System.out.println("Login Successfull..");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            while (attempts < 3) {
                System.out.println("Enter UserName : ");

                String userName = sc.next();
                System.out.println("Enter Password : ");
                String password = sc.next();
                System.out.println("Enter OTP : ");
                int otp = sc.nextInt();

                try {

                    login(userName, password, otp);
                } catch (InvalidUserException e) {
                    System.out.println("InvalidUserException : " + e.getMessage());
                }
                catch (WrongPasswordException e) {
                    System.out.println("WrongPasswordException : " + e.getMessage());
                }
                catch (InvalidOtpException e) {
                    System.out.println("InvalidOtpException : " + e.getMessage());
                }
            }
        } catch (AccountLockedException e) {
            System.out.println("AccountLockedException : " + e.getMessage());
        }
    }
}
