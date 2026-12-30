package fake.java.collections.mutable;

public class AdHocSet<E> {

    private int counter = 0;

    public int size() {
        return this.counter;
    }

    public boolean add(E element) {
        this.counter++;
        return false;
    }

    public AdHocSet(int capacity) {
        //
    }

}
