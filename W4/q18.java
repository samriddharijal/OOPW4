package W4;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class q18 {
    static void verifyVotingEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is below 18.");
        }
        System.out.println("Eligible (age " + age + ").");
    }

    public static void main(String[] args) {
        try {
            verifyVotingEligibility(16);
        } catch (InvalidAgeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}