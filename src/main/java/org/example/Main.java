package org.example;

import commands.CommandFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //the filepath to the tests
        String testName = args[0];
        String basePath = "src/main/resources/" + testName;
        //at every new test we reset the Database to get a new one
        Database.resetInstance();
        Database database = Database.getInstance();

        switch (args.length) {
            case 2:
                String readingFile = args[1] + ".in";
                String OutFile = args[1] + ".out";
                String filePath = args[1] + ".in";

                try {
                    List<String> commands = readCommands(filePath);
                    processCommands(commands, basePath, readingFile, OutFile, database);

                } catch (Exception e) {
                    System.err.println("ERROR reading input file " + e.getMessage());
                }

                break;

            case 4:
                // mai am mai multe fisiere de citit
                break;
        }
    }

    private static List<String> readCommands(String filePath) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filePath));
        return lines.subList(1, lines.size());
    }

    private static void processCommands(List<String> commands, String basePath, String readingFile, String OutFile, Database database) {
        for (String command : commands) {
            String[] parts = command.split("\\|");
            String operation = parts[0].trim();

            CommandFactory.executeCommand(operation, parts, basePath, readingFile, OutFile, database);
        }
    }

}
