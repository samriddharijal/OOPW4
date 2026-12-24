package W4;

public class q25 {
    // Uses 'throw' to instantiate and throw a specific exception object
    static void validatePositive(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Value must be positive.");
        }
    }

    // Uses 'throws' to declare that checked/unhandled failure may propagate out
    static int computeDouble(int n) throws IllegalArgumentException {
        validatePositive(n);
        return n * 2;
    }

    public static void main(String[] args) {
        try {
            System.out.println(computeDouble(-4));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught in main: " + e.getMessage());
        }
    }
}