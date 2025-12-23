package co.istad.exception;


public class InvalidEmailPatternException extends UserAppInvalid {
    public InvalidEmailPatternException(String message) {
        super(message);
    }
}