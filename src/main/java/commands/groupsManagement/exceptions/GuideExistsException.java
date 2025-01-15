package commands.groupsManagement.exceptions;

public class GuideExistsException extends RuntimeException {
    public GuideExistsException(String message) {
        super(message);
    }
}
