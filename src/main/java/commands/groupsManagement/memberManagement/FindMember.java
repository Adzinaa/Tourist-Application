package commands.groupsManagement.memberManagement;

import commands.groupsManagement.BaseCommand;
import commands.groupsManagement.exceptions.GroupNotExistsException;
import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;
import java.io.BufferedWriter;

public class FindMember extends BaseCommand {
    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group mainGroup, Database database) throws Exception {
        throw new GroupNotExistsException(Messages.GroupNotExistsException(museumCode, timeTable) +
                "  ## (find member: " + person.toString() + ")");
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person, Database database) throws Exception {
        if(mainGroup.getMembers().contains(person)) {
            writer.write(Messages.PersonFound(museumCode, timeTable) + "member found: " + person.toString());
        } else {
            writer.write(Messages.PersonFound(museumCode, timeTable) + "member not exists: " + person.toString());
        }

    }
}
