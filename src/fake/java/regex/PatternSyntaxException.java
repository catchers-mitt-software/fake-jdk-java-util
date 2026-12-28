package fake.java.regex;

public class PatternSyntaxException extends RuntimeException {

  // TODO: Write tests for this
  @Override
  public String getMessage() {
    return "super.getMessage()";
  }

  public PatternSyntaxException(String message) {
        super(message);
    }

}
