package W4;

public class q8 {
    public static void main(String[] args) {
        int[] numbers = {10, 0, 5};

        try {
            System.out.println("Outer try started.");
            try {
                int result = numbers[0] / numbers[1];
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: division failed.");
            }
            System.out.println(numbers[10]); // Handled by outer catch
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: index out of range.");
        }
    }
}
