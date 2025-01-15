package commands.groupsManagement.exceptions;

public class PersonNotExistsException extends RuntimeException {
    public PersonNotExistsException(String message) {
        super(message);
    }
}
