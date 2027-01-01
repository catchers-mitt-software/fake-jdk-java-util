package fake.java.collections.mutable;

/**
 * Since the ad hoc collections are intended for use only for testing purposes,
 * they're not meant to grow beyond what is necessary for unit tests. If I make
 * a mistake in the use of an ad hoc collection and write a test that tries to
 * add elements beyond the stated initial capacity, the test will error out with
 * this exception (or fail in the case of TestNG).
 * @author Alonso del Arte
 */
public class AdHocCapacityReachedException extends RuntimeException {

    public AdHocCapacityReachedException(int capacity) {
        super("Ad hoc collection was only designated for capacity " + capacity);
    }

}
