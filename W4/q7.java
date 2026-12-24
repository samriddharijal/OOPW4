package W4;

public class q7 {
    public static void main(String[] args) {
        String[] inputs = {"42", "abc", null};

        for (String item : inputs) {
            try {
                int parsed = Integer.parseInt(item);
                System.out.println("Parsed: " + (100 / parsed));
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer format.");
            } catch (ArithmeticException e) {
                System.out.println("Division by zero.");
            } catch (NullPointerException e) {
                System.out.println("Input was null.");
            }
        }
    }
}
