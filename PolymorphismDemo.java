// 1. Compile-Time Polymorphism (Method Overloading)
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

// 2. Runtime Polymorphism (Method Overriding)
class Payment {
    void pay(double amount) {
        System.out.println("Generic payment: ₹" + amount);
    }
}

class UpiPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid via UPI: ₹" + amount);
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid via Card: ₹" + amount);
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        // Compile-Time: resolved by parameters
        Calculator calc = new Calculator();
        System.out.println(calc.add(10, 20));
        System.out.println(calc.add(10, 20, 30));
        System.out.println(calc.add(10.5, 20.5));

        System.out.println("---");

        // Runtime: resolved by actual object ('new ...')
        Payment payment = new UpiPayment();
        payment.pay(500.0);

        payment = new CardPayment();
        payment.pay(1200.0);
    }
}