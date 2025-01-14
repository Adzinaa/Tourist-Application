package commands;

import org.example.Database;

public interface Command {
    void execute(String[] parts, String basePath, String readingFile, String outfile, Database database);
}
