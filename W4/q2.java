package W4;

public class q2 {
    public static void main(String[] args) {
        int numerator = 25;
        int denominator = 0;

        try {
            int quotient = numerator / denominator;
            System.out.println("Quotient: " + quotient);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }
    }

}