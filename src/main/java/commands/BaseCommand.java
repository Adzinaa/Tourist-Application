package commands;

import org.example.Database;
import org.example.Group;
import org.example.Messages;
import org.example.persons.Person;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public abstract class BaseCommand implements Command {

    @Override
    public final void execute(String[] parts, String basePath,
                              String readingFile, String outfile, Database database) {

        Path outPath = Paths.get(outfile);
        database = Database.getInstance();

        Integer museumCode = Integer.parseInt(parts[9].trim());
        String timeTable = parts[10];
        Person person = PersonParser.parsePerson(parts);

        try (BufferedWriter writer = Files.newBufferedWriter(outPath,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

            Group mainGroup = database.getGroups().stream()
                    .filter(group -> group.getMuseumCode().equals(museumCode) &&
                            group.getTimetable().equals(timeTable))
                    .findFirst()
                    .orElse(null);

            if (mainGroup == null) {
                handleGroupNotFound(writer, museumCode, timeTable, person, mainGroup, database);
            } else {
                executeSpecific(writer, mainGroup, museumCode, timeTable, person);
            }

            writer.newLine();
        } catch (Exception e) {
            System.out.println("Eroare la procesarea comenzii: " + e.getMessage());
        }
    }

    protected abstract void handleGroupNotFound(BufferedWriter writer, Integer museumCode,
                                                String timeTable, Person person, Group mainGroup,
                                                Database database) throws Exception;

    protected abstract void executeSpecific(BufferedWriter writer, Group mainGroup,
                                            Integer museumCode, String timeTable,
                                            Person person) throws Exception;
}
