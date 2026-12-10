import java.util.Scanner;

// Checked exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

// Unchecked exception
class InvalidEmailException extends RuntimeException {
    InvalidEmailException(String msg) {
        super(msg);
    }
}

class ServiceException extends Exception {
    ServiceException(String msg, Throwable cause) {
        super(msg, cause);
    }
}

public class Program8 {
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18 || age > 60)
            throw new InvalidAgeException("Age must be between 18 and 60");
    }

    static void checkEmail(String email) {
        int at = email.indexOf('@');
        if (at == -1 || email.indexOf('.', at) == -1)
            throw new InvalidEmailException("Invalid email format");
    }

    static int lowLevel() {
        return 10 / 0; // ArithmeticException
    }

    static void serviceLevel() throws ServiceException {
        try {
            lowLevel();
        } catch (ArithmeticException e) {
            throw new ServiceException("Service failed", e); // chaining
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter email: ");
        String email = sc.next();
        try {
            checkAge(age);
            checkEmail(email);
            System.out.println("Valid details for " + name);
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidEmailException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            serviceLevel();
        } catch (ServiceException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Original cause: " + e.getCause());
        }
    }
}
