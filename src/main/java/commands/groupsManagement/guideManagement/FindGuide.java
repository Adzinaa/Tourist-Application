package commands.groupsManagement.guideManagement;

import commands.groupsManagement.BaseCommand;
import commands.groupsManagement.exceptions.GroupNotExistsException;
import commands.groupsManagement.exceptions.GuideTypeException;
import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;

import java.io.BufferedWriter;

public class FindGuide extends BaseCommand {
    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person, Group mainGroup,
                                       Database database) throws Exception {
        throw new GroupNotExistsException(Messages.GroupNotExistsException(museumCode, timeTable) +
                "  ## (find guide: " + person.toString() + ")");
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person, Database database) throws Exception {
        if(person instanceof Person) {
            if(mainGroup.getGuide().equals(person)) {
                writer.write(Messages.PersonFound(museumCode, timeTable) +
                        "guide found: " + person.toString());
            } else {
                writer.write(Messages.PersonFound(museumCode, timeTable) +
                        "guide not exists: " + person.toString());
            }
        } else {
            throw new GuideTypeException(Messages.GuideTypeException(museumCode, timeTable, person));
        }
    }
}
