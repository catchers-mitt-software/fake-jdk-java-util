package fake.java.collections.mutable;

public class AdHocSet<E> {

    private int counter = 0;

    private final int max;

    public int size() {
        return this.counter;
    }

    // TODO: Write tests for this
    public boolean add(E element) {
        if (this.counter == this.max) {
            throw new AdHocCapacityReachedException(this.max);
        }
        this.counter++;
        return false;
    }

    // TODO: Write tests for this
    public boolean contains(E element) {
        return false;
    }

    public AdHocSet(int capacity) {
        this.max = capacity;
    }

}
