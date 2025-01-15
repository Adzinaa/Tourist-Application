package commands.groupsManagement.guideManagement;

import commands.groupsManagement.BaseCommand;
import commands.groupsManagement.exceptions.GroupNotExistsException;
import org.example.*;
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
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person, Database database) throws Exception {
        Museum museum = database.getMuseumByCode(museumCode);
        mainGroup.resetGuide(museum);
        writer.write(Messages.RemoveGuide(museumCode, timeTable, person));
    }
}
