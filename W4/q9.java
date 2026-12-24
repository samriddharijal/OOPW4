package W4;

public class q9 {
    static void setPercentage(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
        System.out.println("Saved score: " + score);
    }

    public static void main(String[] args) {
        try {
            setPercentage(125);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
    }
}