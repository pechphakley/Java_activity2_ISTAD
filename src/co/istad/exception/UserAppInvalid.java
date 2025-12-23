package co.istad.exception;




public class UserAppInvalid extends RuntimeException {
    public UserAppInvalid() {
        super();
    }

    public UserAppInvalid(String message) {
        super(message);
    }
}