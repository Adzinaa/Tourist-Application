package commands.groupsManagement.memberManagement;

import commands.BaseCommand;
import commands.groupsManagement.GroupNotExistsException;
import commands.groupsManagement.PersonNotExistsException;
import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;

import java.io.BufferedWriter;

public class RemoveMember extends BaseCommand {

    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group maingroup, Database database) throws Exception {
        throw new GroupNotExistsException
                (Messages.GroupNotExistsExceptionRemove(museumCode, timeTable, person));
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup, Integer museumCode, String timeTable, Person person) throws Exception {
        if (mainGroup.getMembers().contains(person)) {
            mainGroup.getMembers().remove(person);
            writer.write(Messages.RemoveMember(museumCode, timeTable, person));
        } else {
            throw new PersonNotExistsException
                    (Messages.PersonNotExistsException(museumCode, timeTable, person));
        }
    }
}
