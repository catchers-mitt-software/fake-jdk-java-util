package fake.java.regex;

public class Matcher implements MatchResult {

    // TODO: Write tests for this
    @Override
    public int groupCount() {
        return 0;
    }

    // TODO: Write tests for this
    @Override
    public int start() {
        return Integer.MIN_VALUE;
    }

    // TODO: Write tests for this
    @Override
    public int start(int group) {
        return Integer.MIN_VALUE;
    }

    // TODO: Write tests for this
    @Override
    public String group() {
        return "IMPLEMENTED NOT YET";
    }

    // TODO: Write tests for this
    @Override
    public String group(int group) {
        return "NOT YET IMPLEMENTED";
    }

    // TODO: Write tests for this
    @Override
    public int end() {
        return Integer.MAX_VALUE;
    }

    // TODO: Write tests for this
    @Override
    public int end(int group) {
        return Integer.MAX_VALUE;
    }

    private Matcher() {
        //
    }

}
