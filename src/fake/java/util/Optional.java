package fake.java.util;

public class Optional<T> {


    // TODO: Write tests for this, maybe starting with empty Optional
    public boolean isPresent() {
        return true;
    }

    // TODO: Write tests for this, maybe starting with empty Optional
    public T get() {
        return null;
    }

    // TODO: Write tests for this
    public static <T> Optional<T> empty() {
        return new Optional<T>();
    }

    // TODO: Write tests for this
    public static <T> Optional<T> of(T value) {
        return new Optional<>(value);
    }

    private Optional() {
        //
    }

    private Optional(T object) {
        //
    }

}
