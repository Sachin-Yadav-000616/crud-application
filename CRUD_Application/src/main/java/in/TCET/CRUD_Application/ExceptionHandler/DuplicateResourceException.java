package in.TCET.CRUD_Application.ExceptionHandler;

public class DuplicateResourceException extends RuntimeException{
    public DuplicateResourceException(String message) {
        super(message);
    }
}
