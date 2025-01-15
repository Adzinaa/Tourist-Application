package commands.groupsManagement.memberManagement;

import commands.groupsManagement.BaseCommand;
import commands.groupsManagement.exceptions.GroupNotExistsException;
import commands.groupsManagement.exceptions.PersonNotExistsException;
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
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person, Database database) throws Exception {
        if (mainGroup.getMembers().contains(person)) {
            mainGroup.removeMember(person);
            writer.write(Messages.RemoveMember(museumCode, timeTable, person));
        } else {
            throw new PersonNotExistsException
                    (Messages.PersonNotExistsException(museumCode, timeTable, person));
        }
    }
}
