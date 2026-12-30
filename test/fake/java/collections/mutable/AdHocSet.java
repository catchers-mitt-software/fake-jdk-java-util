package fake.java.collections.mutable;

public class AdHocSet<E> {

    private int counter = 0;

    private final int max;

    public int size() {
        return this.counter;
    }

    public boolean add(E element) {
        if (this.counter == this.max) {
            String excMsg = "Capacity " + this.max + " had been reached";
            throw new AdHocCapacityReachedException(this.max);
        }
        this.counter++;
        return false;
    }

    public AdHocSet(int capacity) {
        this.max = capacity;
    }

}
