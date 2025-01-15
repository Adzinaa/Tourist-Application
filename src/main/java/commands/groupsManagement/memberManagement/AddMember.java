package commands.groupsManagement.memberManagement;

import commands.groupsManagement.BaseCommand;
import commands.groupsManagement.exceptions.GroupNotExistsException;
import commands.groupsManagement.exceptions.GroupThresholdException;
import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;

import java.io.BufferedWriter;

public class AddMember extends BaseCommand {

    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group mainGroup, Database database) throws Exception {
        throw new GroupNotExistsException
                (Messages.GroupNotExistsExceptionAdd(museumCode, timeTable, person));
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person, Database database) throws Exception {
        if(mainGroup.getGroupSize() < 10) {
            mainGroup.addMember(person);
            writer.write(Messages.AddMember(museumCode, timeTable, person));
        } else {
            throw new GroupThresholdException
                    (Messages.GroupThresholdException(museumCode, timeTable, person));
        }
    }
}
