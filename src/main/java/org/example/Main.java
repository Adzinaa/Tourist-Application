package org.example;

import commands.CommandDispatcher;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        //the filepath to the tests
        String testName = args[0];
        String basePath = "src/main/resources/" + testName;
        //at every new test we reset the Database to get a new one
        Database.resetInstance();
        Database database = Database.getInstance();

        //switch logic based on the number of arguments passed
        switch (args.length) {
            case 2:
                handleSingleFile(args[1], basePath, database);
                break;

            case 4:
                handleMultipleFiles(args, basePath, database);
                break;
        }
    }

    //to only write in one file
    private static void handleSingleFile(String fileName, String basePath, Database database) throws IOException {
        String readingFile = fileName + ".in";
        String outFile = fileName + ".out";

        List<String> commands = readCommands(readingFile);
        processCommands(commands, basePath, readingFile, outFile, database);
    }

    //multiple files to manage
    private static void handleMultipleFiles(String[] args, String basePath, Database database) throws IOException {
        List<String> filePaths = new ArrayList<>();

        for (int i = 1; i < args.length; i++) {
            filePaths.add(args[i]);
        }

        for (String filePath : filePaths) {
            //reading the files and processing the commands
            String readingFile = filePath + ".in";
            String outFile = filePath + ".out";

            List<String> commands = readCommands(readingFile);
            processCommands(commands, basePath, readingFile, outFile, database);
        }
    }

    private static List<String> readCommands(String filePath) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filePath));
        //removing the first line
        return lines.subList(1, lines.size());
    }

    private static void processCommands(List<String> commands, String basePath, String readingFile, String OutFile, Database database) {
        for (String command : commands) {
            //separating the commands by | separator
            String[] parts = command.split("\\|");
            String operation = parts[0].trim();

            CommandDispatcher.executeCommand(operation, parts, basePath, readingFile, OutFile, database);
        }
    }

}
