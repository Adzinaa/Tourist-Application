package commands;

import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;
import org.example.persons.Professor;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AddGuide extends BaseCommand {

    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group mainGroup, Database database) throws Exception {
        mainGroup = new Group(museumCode, timeTable);
        database.addGroup(mainGroup);
        executeSpecific(writer, mainGroup, museumCode, timeTable, person);
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person) throws Exception {
        if(person instanceof Professor) {
            //we verify if we already have a guide
            if (mainGroup.getGuide() != null) {
                writer.write(Messages.GuideExistsException(museumCode, timeTable, mainGroup.getGuide()));
            } else {
                //adding the guide
                mainGroup.addGuide((Professor) person);
                writer.write(Messages.AddGuide(museumCode, timeTable, person));
            }

        } else {
            writer.write(Messages.GuideTypeException(museumCode, timeTable, person));
        }
    }
}
