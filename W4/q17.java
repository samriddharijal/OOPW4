package W4;

class ConfigMissingException extends Exception { // Checked
    ConfigMissingException(String message) {
        super(message);
    }
}

class InvalidFlagException extends RuntimeException { // Unchecked
    InvalidFlagException(String message) {
        super(message);
    }
}

public class q17 {
    static void loadConfig(boolean exists) throws ConfigMissingException {
        if (!exists) {
            throw new ConfigMissingException("app.properties not found.");
        }
    }

    static void parseFlag(boolean valid) {
        if (!valid) {
            throw new InvalidFlagException("Unsupported flag value.");
        }
    }

    public static void main(String[] args) {
        try {
            loadConfig(false);
        } catch (ConfigMissingException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        try {
            parseFlag(false);
        } catch (InvalidFlagException e) {
            System.out.println("Unchecked: " + e.getMessage());
        }
    }
}