package commands;

public interface Command {
    void execute(String[] parts, String basePath, String readingFile, String outfile);
}
