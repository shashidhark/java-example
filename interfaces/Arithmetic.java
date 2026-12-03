// 1. Base interface declaring addition and subtraction
interface BasicOperations {
    double add(double a, double b);
    double subtract(double a, double b);
}

// 2. Derived interface extending BasicOperations with multiplication and division
interface AdvancedOperations extends BasicOperations {
    double multiply(double a, double b);
    double divide(double a, double b);
}

// 3. Class implementing AdvancedOperations (must define all four methods)
class Calculator implements AdvancedOperations {

    
    public double add(double a, double b) {
        return a + b;
    }

    
    public double subtract(double a, double b) {
        return a - b;
    }

    
    public double multiply(double a, double b) {
        return a * b;
    }

    
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }
}

// 4. Main class to demonstrate all four operations
public class CalculatorDemo {
    public static void main(String[] args) {
        AdvancedOperations calc = new Calculator();

        double x = 20.0;
        double y = 5.0;

        System.out.println("Numbers: x = " + x + ", y = " + y);
        System.out.println("Addition:       " + calc.add(x, y));
        System.out.println("Subtraction:    " + calc.subtract(x, y));
        System.out.println("Multiplication: " + calc.multiply(x, y));
        System.out.println("Division:       " + calc.divide(x, y));
    }
}