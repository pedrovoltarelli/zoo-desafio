package exception;

public class InvalidTimeException extends RuntimeException {
    public InvalidTimeException(String message) {
        super("Tempo no zoológico expirado!");
    }
}
