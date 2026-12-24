package W4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class q22 {
    public static void main(String[] args) {
        try (Scanner console = new Scanner(System.in)) {
            System.out.print("Enter filename: ");
            String fileName = console.nextLine().trim();

            try (Scanner fileReader = new Scanner(new File(fileName))) {
                while (fileReader.hasNextLine()) {
                    System.out.println(fileReader.nextLine());
                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + fileName);
            }
        }
    }
}
