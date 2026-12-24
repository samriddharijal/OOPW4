package W4;

import java.util.Scanner;

class NegativeNumberException extends Exception {
    NegativeNumberException(String message) {
        super(message);
    }
}

public class q6 {
    static void validateNonNegative(int value) throws NegativeNumberException {
        if (value < 0) {
            throw new NegativeNumberException("Number cannot be negative: " + value);
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();
            validateNonNegative(number);
            System.out.println("Valid number: " + number);
        } catch (NegativeNumberException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
