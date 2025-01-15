package commands.groupsManagement.exceptions;

public class GroupNotExistsException extends RuntimeException {
    public GroupNotExistsException(String message) {

      super(message);
    }
}
