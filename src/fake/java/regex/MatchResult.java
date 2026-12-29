package fake.java.regex;

public interface MatchResult {

    int groupCount();

    int start();

    int start(int group);

    String group();

    String group(int group);

    int end();

    int end(int group);

}
