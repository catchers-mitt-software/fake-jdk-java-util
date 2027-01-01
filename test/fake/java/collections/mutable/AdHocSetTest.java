package fake.java.collections.mutable;

import java.time.LocalDateTime;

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
    void testContainsNoElementAtFirst() {
        int capacity = 5;
        AdHocSet<LocalDateTime> instance = new AdHocSet<>(capacity);
        LocalDateTime element = LocalDateTime.now();
        boolean opResult = instance.contains(element);
        String msg = "Empty set should not contain " + element;
        assert !opResult : msg;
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

    @Test
    void testTryingToAddPastCapacityCausesException() {
        int capacity = 16 + (int) (System.currentTimeMillis() % 16);
        AdHocSet<Byte> instance = new AdHocSet<>(capacity);
        for (byte b = 0; b < capacity; b++) {
            instance.add(b);
        }
        String message = "After reaching capacity " + capacity
                + ", add to ad hoc set should cause exception";
        Throwable t = assertThrows(AdHocCapacityReachedException.class, () -> {
            instance.add((byte) capacity);
            System.out.println(message
                    + ", not allowed adding one more element");
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        String numStr = Integer.toString(capacity);
        String containsMsg = "Exception message should contain \"" + numStr
                + "\"";
        assert excMsg.contains(numStr) : containsMsg;
        System.out.println("\"" + excMsg + "\"");
    }

}
