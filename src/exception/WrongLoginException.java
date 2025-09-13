package exception;

public class WrongLoginException extends RuntimeException {
    public WrongLoginException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public WrongLoginException(Throwable cause) {
        super(cause);
    }

    public WrongLoginException(String message, Throwable cause) {
        super(message, cause);
    }

    public WrongLoginException(String message) {
        super(message);
    }

    public WrongLoginException() {
    }
}
