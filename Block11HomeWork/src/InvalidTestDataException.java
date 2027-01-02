public class InvalidTestDataException extends Exception {

    public InvalidTestDataException(String message) {
        super(message);
    }

    public InvalidTestDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
