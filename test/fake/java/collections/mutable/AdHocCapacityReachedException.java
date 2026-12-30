package fake.java.collections.mutable;

public class AdHocCapacityReachedException extends RuntimeException {

    public AdHocCapacityReachedException(int capacity) {
        super("Ad hoc collection was only designated for capacity " + capacity);
    }

}
