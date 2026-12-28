package fake.java.util;

public class NoSuchElementException extends RuntimeException {

    // TODO: Write tests for this
    @Override
    public String getMessage() {
        return "super.getMessage()";
    }

    public NoSuchElementException(String message) {
        super(message);
    }

}
