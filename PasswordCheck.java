import java.util.Scanner;

class WeakPasswordException extends Exception {
    WeakPasswordException(String message) {
        super(message);
    }
}

public class PasswordCheck {

    static void validate(String password) throws WeakPasswordException {
        boolean hasDigit = false;

        for (char ch : password.toCharArray()) {
            if (Character.isDigit(ch)) {
                hasDigit = true;
                break;
            }
        }

        if (!hasDigit) {
            throw new WeakPasswordException("Password must contain a digit.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            validate(password);
            System.out.println("Password is valid.");
        }
        catch (WeakPasswordException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}