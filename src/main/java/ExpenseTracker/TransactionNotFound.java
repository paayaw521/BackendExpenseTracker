package ExpenseTracker;

public class TransactionNotFound extends RuntimeException {
    public TransactionNotFound() {
        super("Task not found");
    }

    public TransactionNotFound(String message) {
        super(message);
    }
}
