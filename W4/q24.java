package W4;

public class q24 {
    static int safeParseOrDefault(String raw, int fallback) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException | NullPointerException e) {
            return fallback;
        }
    }

    public static void main(String[] args) {
        String[] ports = {"8080", "invalid", "9090"};
        for (String p : ports) {
            int port = safeParseOrDefault(p, 8000);
            System.out.println("Starting service on port " + port);
        }
    }
}