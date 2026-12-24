package W4;

public class q20 {
    static void loadUserProfile() throws Exception {
        try {
            throw new NumberFormatException("Corrupt user ID 'abc'");
        } catch (NumberFormatException cause) {
            throw new Exception("Failed to load user profile", cause);
        }
    }

    public static void main(String[] args) {
        try {
            loadUserProfile();
        } catch (Exception e) {
            System.out.println("Outer message: " + e.getMessage());
            System.out.println("Root cause: " + e.getCause().getClass().getSimpleName()
                    + " - " + e.getCause().getMessage());
        }
    }
}