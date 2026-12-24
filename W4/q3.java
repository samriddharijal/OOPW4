package W4;

/*
 * Throwable
 *  ├── Error (OutOfMemoryError, StackOverflowError)
 *  └── Exception
 *       ├── RuntimeException (Unchecked)
 *       │    ├── ArithmeticException
 *       │    ├── NullPointerException
 *       │    └── IndexOutOfBoundsException (ArrayIndexOutOfBoundsException)
 *       └── Checked Exceptions (IOException, FileNotFoundException, SQLException)
 */
public class q3 {
    public static void main(String[] args) {
        Throwable t = new ArithmeticException("Math failure");
        Exception ex = (Exception) t;
        RuntimeException rex = (RuntimeException) ex;

        System.out.println("Throwable -> " + t.getClass().getSimpleName());
        System.out.println("Exception -> " + ex.getClass().getSimpleName());
        System.out.println("RuntimeException -> " + rex.getClass().getSimpleName());
    }
}
