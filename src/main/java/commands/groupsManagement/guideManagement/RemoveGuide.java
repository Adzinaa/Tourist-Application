package commands.groupsManagement.guideManagement;

import commands.BaseCommand;
import commands.groupsManagement.GroupNotExistsException;
import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;

import java.io.BufferedWriter;

public class RemoveGuide extends BaseCommand {

    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group mainGroup, Database database) throws Exception {
        throw new GroupNotExistsException(Messages.GroupNotExistsExceptionRemove(museumCode, timeTable, person));
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup, Integer museumCode, String timeTable, Person person) throws Exception {
        mainGroup.resetGuide();
        writer.write(Messages.RemoveGuide(museumCode, timeTable, person));
    }
}
