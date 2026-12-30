package fake.java.collections.mutable;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AdHocSetTest {

    @Test
    void testSizeZeroAtFirst() {
        AdHocSet<AdHocSetTest> instance = new AdHocSet<>(10);
        String message = "Set should be empty at first";
        assertEquals(0, instance.size(), message);
    }

    @Test
    void testSize() {
        System.out.println("size");
        int capacity = 10;
        AdHocSet<Integer> instance = new AdHocSet<>(capacity);
        String msgPartA = "Having added ";
        String msgPartB = " element(s) to set, that should be its size";
        for (int expected = 1; expected <= capacity; expected++) {
            instance.add(expected);
            int actual = instance.size();
            String message = msgPartA + expected + msgPartB;
            assertEquals(expected, actual, message);
        }
    }

}
