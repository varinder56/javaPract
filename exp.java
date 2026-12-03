

// 1. Checked Custom Exception (caller MUST handle with try-catch or throws)
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// 2. Unchecked Custom Exception (no throws required - preferred in Spring Boot)
class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}

public class exp {

    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Not enough balance! Available: ₹" + balance);
        }
        System.out.println("Withdrawn: ₹" + amount);
    }

    public static void main(String[] args) {
        try {
            withdraw(1000, 1500);
        } catch (InsufficientBalanceException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}


/*
        java.io.Serializable  (Interface)
                           ▲
                           │ implements
                           │
                   java.lang.Object     (Class)
                           ▲
                           │ extends
                           │
                  java.lang.Throwable   (Class — root of all errors & exceptions)
                    ▲              ▲
          extends   │              │   extends
     ┌──────────────┘              └──────────────┐
     │                                            │
java.lang.Error                          java.lang.Exception
(JVM/System crash — DO NOT catch)        (Checked Exceptions — MUST handle)
 ├── OutOfMemoryError                     ├── IOException
 ├── StackOverflowError                   │    └── FileNotFoundException
 └── VirtualMachineError                  ├── SQLException
                                          ├── ClassNotFoundException
                                          └── CustomCheckedException (extends Exception)


                                          java.lang.Exception
                                                   ▲
                                                   │ extends
                                                   │
                                         java.lang.RuntimeException
                                         (Unchecked Exceptions — NO try-catch/throws required)
                                          ├── ArithmeticException
                                          ├── NullPointerException
                                          ├── ArrayIndexOutOfBoundsException
                                          ├── IllegalArgumentException
                                          │    └── NumberFormatException
                                          └── CustomUncheckedException (extends RuntimeException)


*/