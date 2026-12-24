package W4;

import java.io.FileReader;
import java.io.IOException;

public class q5 {
    static void readCheckedFile() throws IOException {
        try (FileReader reader = new FileReader("missing.txt")) {
            reader.read();
        }
    }

    static void causeUnchecked() {
        String s = null;
        System.out.println(s.toLowerCase());
    }

    public static void main(String[] args) {
        try {
            readCheckedFile(); // Compiler enforces handling or declaring
        } catch (IOException e) {
            System.out.println("Checked exception handled: " + e.getMessage());
        }

        try {
            causeUnchecked(); // Compiler does not force handling
        } catch (NullPointerException e) {
            System.out.println("Unchecked exception handled: " + e.getClass().getSimpleName());
        }
    }
}