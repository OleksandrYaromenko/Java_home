package NotFound;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String entity, String details) {
        super(entity + " Not Found " + details);
    }
}
