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

public class AddMember implements Command {
    @Override
    public void execute(String[] parts, String basePath, String readingFile, String outfile, Database database) {
        Path outPath = Paths.get(outfile);
        Person member = PersonParser.parsePerson(parts);

        Integer museumCode = Integer.parseInt(parts[9].trim());
        String timeTable = parts[10];

        database = Database.getInstance();

        Group mainGroup = database.getGroups().stream().
                filter(group -> group.getMuseumCode().equals(museumCode)
                        && group.getTimetable().equals(timeTable))
                .findFirst()
                .orElse(null);

        try(BufferedWriter writer = Files.newBufferedWriter(outPath,
                StandardOpenOption.APPEND, StandardOpenOption.CREATE)) {

            if (mainGroup != null) {
                if (mainGroup.getGroupSize() < 10) {
                    mainGroup.addMember(member);
                    writer.write(Messages.AddMember(museumCode, timeTable, member));
                } else {
                    writer.write(Messages.GroupThresholdException(museumCode, timeTable, member));
                }
            } else {
                writer.write(Messages.GroupNotExistsExceptionAdd(museumCode, timeTable, member));
            }
            writer.newLine();

        } catch (Exception e) {
            System.out.println("BUBAAAA");
        }

    }
}
