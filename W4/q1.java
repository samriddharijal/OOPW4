package W4;

public class q1 {
    static void causeStackOverflow(int depth) {
        causeStackOverflow(depth + 1);
    }

    public static void main(String[] args) {
        try {
            int result = 10 / 0; // Recoverable Exception
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        try {
            causeStackOverflow(1); // JVM Error
        } catch (StackOverflowError e) {
            System.out.println("Caught Error (generally not recommended): " + e.getClass().getSimpleName());
        }
    }
}