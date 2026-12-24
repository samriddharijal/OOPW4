package W4;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) { super(msg); }
}

class AccountLockedException extends Exception {
    AccountLockedException(String msg) { super(msg); }
}

public class q23 {
    static void withdraw(boolean locked, double balance, double amount)
            throws AccountLockedException, InsufficientBalanceException {
        if (locked) {
            throw new AccountLockedException("Account is locked.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }
        System.out.println("Withdrawal successful. Remaining: " + (balance - amount));
    }

    public static void main(String[] args) {
        try {
            withdraw(false, 100.0, 250.0);
        } catch (AccountLockedException e) {
            System.out.println("Security error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Billing error: " + e.getMessage());
        }
    }
}