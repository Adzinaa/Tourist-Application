package commands.groupsManagement.guideManagement;

import commands.BaseCommand;
import commands.groupsManagement.GuideExistsException;
import commands.groupsManagement.GuideTypeException;
import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;
import org.example.persons.Professor;

import java.io.BufferedWriter;

public class AddGuide extends BaseCommand {

    @Override
    protected void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                       String timeTable, Person person,
                                       Group mainGroup, Database database) throws Exception {
        //creating a new group and adding it to the database
        mainGroup = new Group(museumCode, timeTable);
        database.addGroup(mainGroup);

        executeSpecific(writer, mainGroup, museumCode, timeTable, person);
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person) throws Exception {
        //the guide has to be a professor
        if(person instanceof Professor) {
            //verifying if we already have a guide
            if (mainGroup.getGuide() != null) {
                throw new GuideExistsException(Messages.GuideExistsException(museumCode, timeTable, mainGroup.getGuide()));
            } else {
                //adding the guide to the group
                mainGroup.addGuide((Professor) person);
                //trb sa gestionez exceptiile
                writer.write(Messages.AddGuide(museumCode, timeTable, person));
            }

        } else {
            throw new GuideTypeException(Messages.GuideTypeException(museumCode, timeTable, person));
        }
    }
}
