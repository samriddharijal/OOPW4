package W4;

public class q16 {
    static void processPayment() {
        try {
            throw new IllegalStateException("Gateway timeout");
        } catch (IllegalStateException e) {
            System.out.println("Logging before rethrow: " + e.getMessage());
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            processPayment();
        } catch (IllegalStateException e) {
            System.out.println("Main received rethrown exception: " + e.getMessage());
        }
    }
}
