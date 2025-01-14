package commands;

import org.example.Database;
import org.example.Group;
import org.example.persons.Person;

import java.io.BufferedWriter;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class RemoveGuide implements Command {
    @Override
    public void execute(String[] parts, String basePath, String readingFile, String outfile, Database database) {
        Path outPath = Paths.get(outfile);

        Person searchedGuide = PersonParser.parsePerson(parts);

        Integer museumCode = Integer.parseInt(parts[9].trim());
        String timeTable = parts[10];

        database = Database.getInstance();

        Group mainGroup = database.getGroups().stream().
                filter(group -> group.getMuseumCode().equals(museumCode)
                        && group.getTimetable().equals(timeTable))
                .findFirst()
                .orElse(null);

        try (BufferedWriter writer = Files.newBufferedWriter(outPath,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

            //seeing if we have a group from witvh to remove
            if(mainGroup == null) {
                writer.write(
                        museumCode + " ## " + timeTable
                                + " ##  GroupNotExistsException: Group does not exist." +
                                " ## (removed member: " + searchedGuide.toString() + ")");
                writer.newLine();
            } else {
                //removing the guide
                mainGroup.resetGuide();
                writer.write(museumCode + " ## " + timeTable + " ## removed guide: " + searchedGuide.toString());
                writer.newLine();
            }

        } catch (Exception e) {
            System.out.println("MIAU");
        }


    }
}
