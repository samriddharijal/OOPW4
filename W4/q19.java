package W4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class q19 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int age = -1;
            while (age < 0) {
                System.out.print("Enter a non-negative age: ");
                try {
                    age = scanner.nextInt();
                    if (age < 0) {
                        System.out.println("Age cannot be negative. Try again.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Please enter digits only.");
                    scanner.nextLine(); // Clear invalid token
                }
            }
            System.out.println("Accepted age: " + age);
        }
    }
}
