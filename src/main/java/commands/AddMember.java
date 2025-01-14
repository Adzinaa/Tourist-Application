package commands;

import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;
import org.example.persons.Professor;

import java.io.BufferedWriter;

public class AddMember extends BaseCommand {

    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group mainGroup, Database database) throws Exception {
        writer.write(Messages.GroupNotExistsExceptionAdd(museumCode, timeTable, person));
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person) throws Exception {
        if(mainGroup.getGroupSize() < 10) {
            mainGroup.addMember(person);
            writer.write(Messages.AddMember(museumCode, timeTable, person));
        } else {
            writer.write(Messages.GroupThresholdException(museumCode, timeTable, person));
        }
    }
}
