package commands.groupsManagement;

public class PersonNotExistsException extends RuntimeException {
    public PersonNotExistsException(String message) {
        super(message);
    }
}
