package commands;

import org.example.Database;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private static final Map<String, Command> commands = new HashMap<>();

    static {
        //NU UOIDAT SA SCHIMBI GRADLE.BUILD CA L AI SCHIMBATTTT
        commands.put("ADD MUSEUM", new AddMuseum());
    }

    public static void executeCommand(String command, String[] parts,
                                      String basePath, String readingFile, String outFilename) {
        Command cmd = commands.get(command);
        if (cmd != null) {
            cmd.execute(parts, basePath, readingFile, outFilename);
        } else {
            //checking if everything is all right
            System.err.println("UNKNOWN COMMAND: " + command);
        }
    }


}
