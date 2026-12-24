package W4;

public class q12 {
    static String compute(boolean fail) {
        try {
            if (fail) {
                throw new RuntimeException("Boom");
            }
            return "Returned from try";
        } catch (RuntimeException e) {
            return "Returned from catch";
        } finally {
            System.out.println("finally executed before method returned.");
        }
    }

    public static void main(String[] args) {
        System.out.println(compute(false));
        System.out.println(compute(true));
    }
}
