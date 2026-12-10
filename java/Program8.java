import java.util.Scanner;

// Checked exception
class InvalidAgeException extends Exception {
    private static final long serialVersionUID = 1L;

    InvalidAgeException(String msg) {
        super(msg);
    }
}

// Unchecked exception
class InvalidEmailException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    InvalidEmailException(String msg) {
        super(msg);
    }
}

class ServiceException extends Exception {
    private static final long serialVersionUID = 1L;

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
        int dot = (at == -1) ? -1 : email.indexOf('.', at + 1);
        if (at <= 0 || dot <= at + 1 || dot == email.length() - 1)
            throw new InvalidEmailException("Invalid email format");
    }

    static int lowLevel() {
        int zero = 0;
        return 10 / zero; // ArithmeticException
    }

    static void serviceLevel() throws ServiceException {
        try {
            lowLevel();
        } catch (ArithmeticException e) {
            throw new ServiceException("Service failed", e); // chaining
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter age: ");
            int age = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            checkAge(age);
            checkEmail(email);
            System.out.println("Valid details for " + name);
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a valid integer");
        } catch (InvalidAgeException | InvalidEmailException e) {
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
