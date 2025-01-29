package commands.groupsManagement.guideManagement;

import commands.groupsManagement.BaseCommand;
import commands.groupsManagement.exceptions.GuideExistsException;
import commands.groupsManagement.exceptions.GuideTypeException;
import org.example.*;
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

        executeSpecific(writer, mainGroup, museumCode, timeTable, person, database);
    }

    @Override
    protected void executeSpecific(BufferedWriter writer, Group mainGroup,
                                   Integer museumCode, String timeTable,
                                   Person person, Database database) throws Exception {
       Museum museum = database.getMuseumByCode(museumCode);

        //the guide has to be a professor
        if(person instanceof Professor) {
            //verifying if we already have a guide
            if (mainGroup.getGuide() != null) {
                throw new GuideExistsException(Messages.GuideExistsException(museumCode, timeTable, mainGroup.getGuide()));
            } else {
                //adding the guide to the group
                mainGroup.addGuide((Professor) person, museum);
                writer.write(Messages.AddGuide(museumCode, timeTable, person));
            }
        } else {
            throw new GuideTypeException(Messages.GuideTypeException(museumCode, timeTable, person));
        }
    }
}
