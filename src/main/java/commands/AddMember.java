package commands;

import org.example.Database;
import org.example.Group;
import org.example.Person;
import org.example.Professor;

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

            if (mainGroup != null && mainGroup.getGroupSize() < 10) {
                mainGroup.addMember(member);
                writer.write(museumCode + " ## " + timeTable + " ## new member: " + member.toString());
                writer.newLine();
            }

        } catch (Exception e) {
            System.out.println("BUBAAAA");
        }

    }
}
