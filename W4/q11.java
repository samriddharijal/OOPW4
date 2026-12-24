package W4;

public class q11 {
    public static void main(String[] args) {
        try {
            int[] data = {1, 2, 3};
            System.out.println(data[1]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught index error.");
        } finally {
            System.out.println("finally block always runs for cleanup.");
        }
    }
}
