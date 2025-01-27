package ch.resmo.myapp.app.exception;

public class InsufficientPermissionsException extends Exception {
    public InsufficientPermissionsException(String errorMessage) {
        super(errorMessage);
    }
}
