package W4;

import java.io.FileWriter;
import java.io.IOException;

public class q21 {
    public static void main(String[] args) {
        FileWriter writer = null;
        try {
            writer = new FileWriter("output.txt");
            writer.write("Workshop 4 log entry");
        } catch (IOException e) {
            System.out.println("Write failed: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("Failed to close writer: " + e.getMessage());
                }
            }
        }
    }
}