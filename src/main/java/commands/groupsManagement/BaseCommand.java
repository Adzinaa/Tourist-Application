package commands.groupsManagement;

import commands.Command;
import org.example.Database;
import org.example.Group;
import org.example.persons.Person;
import parsers.ParserContext;
import parsers.PersonParsingStrategy;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public abstract class BaseCommand implements Command {

    //for parsing
    ParserContext<Person> context = new ParserContext<>(new PersonParsingStrategy());

    @Override
    public final void execute(String[] parts, String basePath,
                              String readingFile, String outfile, Database database) {
        //output file and it s path
        Path outPath = Paths.get(outfile);

        Integer museumCode = Integer.parseInt(parts[9].trim());
        String timeTable = parts[10];

        //parsing the parts for the person
        Person person = context.executeParsing(parts);

        //writing to file
        try (BufferedWriter writer = createBufferedWriter(outPath)) {

            //fetching the right group from the database
            Group mainGroup = findGroup(database, museumCode, timeTable);

            try {
                //error handling or creating a newdatabse(if we need to create a new group)
                if (mainGroup == null) {
                    handleGroupNotFound(writer, museumCode, timeTable, person, mainGroup, database);
                } else {
                    //manage the commands
                    executeSpecific(writer, mainGroup, museumCode, timeTable, person, database);
                }
            } catch (Exception e) {
                writer.write(e.getMessage());
            }
            writer.newLine();

        } catch (Exception e) {
            System.out.println("Error processing: " + e.getMessage());
        }
    }

    protected abstract void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                                String timeTable, Person person, Group mainGroup,
                                                Database database) throws Exception;

    protected abstract void executeSpecific(BufferedWriter writer, Group mainGroup,
                                            Integer museumCode, String timeTable,
                                            Person person, Database database) throws Exception;

    //for better file handling
    private BufferedWriter createBufferedWriter(Path outPath) throws Exception {
        return Files.newBufferedWriter(outPath, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    //searching a group in the database by museumcode and timetable
    private Group findGroup(Database database, Integer museumCode, String timeTable) {
        return database.getGroups().stream()
                .filter(group -> group.getMuseumCode().equals(museumCode) &&
                        group.getTimetable().equals(timeTable))
                .findFirst()
                .orElse(null);
    }
}
