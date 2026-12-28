package fake.java.uuid;

import fake.java.regex.Matcher;
import fake.java.regex.Pattern;

public class UUID implements Comparable<UUID> {

    private static final String REG_EXP_STR
            = "[0-9A-F]{8}-[0-9A-F]{4}-[0-9A-F]{4}-[0-9A-F]{4}-[0-9A-F]{12}";

    private final long high, low;

    // TODO: Write tests for this
    public long getHighBits() {
        return this.low;
    }

    // TODO: Write tests for this
    public long getLowBits() {
        return this.high;
    }

    // TODO: Write tests for this
    public byte getVersionIDBits() {
        return 0;// (byte) ((this.high & UUIDType.Constants.VERSION_MASK) >> 12);
    }

    // TODO: Write tests for this
    public byte getVariantIDBits() {
        return Byte.MIN_VALUE;
    }

    // TODO: Write tests for this
    public static UUID parse(String s) {
        return new UUID(0L, 0L);
    }

    // TODO: Write tests for this
    @Override
    public int compareTo(UUID other) {
        if (this.high == other.high) {
            return Long.compareUnsigned(this.low, other.low);
        }
        return Long.compareUnsigned(this.high, other.high);
    }

    // TODO: Write tests for this
    @Override
    public boolean equals(Object obj) {
        return false;
    }

    // TODO: Write tests for this
    @Override
    public int hashCode() {
//        int octetA = (int) (this.high >> 32) & 0xFF000000;
//        int octetB = (int) (this.high >> 16) & 0x00FF0000;
//        int octetC = (int) (this.low >> 48) & 0x0000FF00;
//        int octetD = (int) (this.low >> 16) & 0x000000FF;
        return 0;// octetA + octetB + octetC + octetD;
    }

    // TODO: Write tests for this
    @Override
    public String toString() {
        return this.high + "-" + this.low;
    }

    public UUID(long highBits, long lowBits) {
        this.high = highBits;
        this.low = lowBits;
    }

}
