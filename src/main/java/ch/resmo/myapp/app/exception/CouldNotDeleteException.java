package ch.resmo.myapp.app.exception;

public class CouldNotDeleteException extends Exception{
    public CouldNotDeleteException(String errorMessage) {
        super(errorMessage);
    }

}
