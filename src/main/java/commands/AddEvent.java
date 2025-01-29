package commands;

import org.example.Database;
import org.example.Group;
import org.example.Museum;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AddEvent implements Command {
    @Override
    public void execute(String[] parts, String basePath, String readingFile, String outfile, Database database) {
        //getting the filepath and the instance from the database
        Path outPath = Paths.get(outfile);

        //getting the message and ther museum code
        Integer museumCode = Integer.parseInt(parts[1].trim());
        String eventMessage = parts[2];

        //getting the museum and the group to notify
        Museum museum = database.getMuseumByCode(museumCode);
        Group group = database.getGroupByMuseumCode(museumCode);

        try (BufferedWriter writer = Files.newBufferedWriter
                (outPath, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            museum.addEvent(eventMessage, group, writer);

        }catch (IOException ex) {
            System.out.println(ex);
        }
    }
}
