package W4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class q13 {
    public static void main(String[] args) {
        String path = "sample.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }
    }
}