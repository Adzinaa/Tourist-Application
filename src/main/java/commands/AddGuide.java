package commands;

import org.example.Database;
import org.example.Group;
import org.example.persons.Person;
import org.example.persons.Professor;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AddGuide implements Command {
    @Override
    public void execute(String[] parts, String basePath, String readingFile, String outfile, Database database) {
        //the path to the file
        Path outPath = Paths.get(outfile);

        Person guide = PersonParser.parsePerson(parts);

        Integer museumCode = Integer.parseInt(parts[9].trim());
        String timeTable = parts[10];

        database = Database.getInstance();

        Group mainGroup = database.getGroups().stream().
                filter(group -> group.getMuseumCode().equals(museumCode)
                        && group.getTimetable().equals(timeTable))
                .findFirst()
                .orElse(null);

        if (mainGroup == null) {
            mainGroup = new Group(museumCode, timeTable);
            database.addGroup(mainGroup);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(outPath,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            //first we verify is we want to add the guide as a student
            if (guide instanceof Professor) {

                //we verify if we already have a guide
                if (mainGroup.getGuide() != null) {
                    writer.write(museumCode + " ## " + timeTable + " ## GuideExistsException: Guide " +
                            "already exists. ## (new guide: " + mainGroup.getGuide().toString() + ")");
                    writer.newLine();
                } else {
                    //adding the guide
                    mainGroup.addGuide((Professor) guide);
                    writer.write(museumCode + " ## " + timeTable + " ## new guide: " + guide.toString());
                    writer.newLine();
                }

            } else {
                    writer.write(museumCode + " ## " + timeTable + " ## GuideTypeException: Guide must be a professor. ## (new guide: "
                            + guide.toString() + ")");
                    writer.newLine();
                }

        } catch (Exception e) {

        }

    }
}
