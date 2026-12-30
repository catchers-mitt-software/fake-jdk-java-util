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

}
