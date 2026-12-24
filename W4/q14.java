package W4;

public class q14 {
    public static void main(String[] args) {
        try {
            String value = "xyz";
            int n = Integer.parseInt(value);
            System.out.println(10 / n);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Handled via multi-catch (" + e.getClass().getSimpleName() + "): " + e.getMessage());
        }
    }
}
