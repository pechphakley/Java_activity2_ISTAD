package co.istad.exception;



public class InvalidUsernameException extends UserAppInvalid {
    public InvalidUsernameException(String message) {
        super(message);
    }
}