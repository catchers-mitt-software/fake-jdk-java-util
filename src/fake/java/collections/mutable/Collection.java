package fake.java.collections.mutable;

public abstract class Collection<E>
        extends fake.java.collections.Collection<E> {

    // TODO: Delete once all "concrete" subclasses have overrides
    @Override
    public int size() {
        return Integer.MIN_VALUE;
    }

}
