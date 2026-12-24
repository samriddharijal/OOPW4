package W4;

import java.io.IOException;

public class q15 {
    static void level3() throws IOException {
        throw new IOException("Disk read failed at level 3");
    }

    static void level2() throws IOException {
        level3();
    }

    static void level1() throws IOException {
        level2();
    }

    public static void main(String[] args) {
        try {
            level1();
        } catch (IOException e) {
            System.out.println("Propagated to main: " + e.getMessage());
        }
    }
}