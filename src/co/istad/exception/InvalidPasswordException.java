package co.istad.exception;


public class InvalidPasswordException extends UserAppInvalid {
    public InvalidPasswordException(String message) {
        super(message);
    }
}