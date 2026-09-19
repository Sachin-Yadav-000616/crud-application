package in.TCET.CRUD_Application.ExceptionHandler;

// User defined Error --> create multiple error according to use case
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
