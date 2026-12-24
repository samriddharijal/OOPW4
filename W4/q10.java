package W4;

public class q10 {
    static double divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Denominator must not be zero.");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        try {
            System.out.println(divide(9, 0));
        } catch (ArithmeticException e) {
            System.out.println("Caller handled error: " + e.getMessage());
        }
    }
}