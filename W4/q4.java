package W4;

public class q4 {
    static void trigger(int mode) {
        try {
            if (mode == 1) {
                int x = 1 / 0;
                System.out.println(x);
            } else if (mode == 2) {
                int[] arr = {1, 2};
                System.out.println(arr[5]);
            } else {
                String text = null;
                System.out.println(text.length());
            }
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("Mode " + mode + " triggered " + e.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        trigger(1);
        trigger(2);
        trigger(3);
    }
}
