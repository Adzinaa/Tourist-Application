package commands;

import commands.groupsManagement.guideManagement.AddGuide;
import commands.groupsManagement.guideManagement.FindGuide;
import commands.groupsManagement.guideManagement.RemoveGuide;
import commands.groupsManagement.memberManagement.AddMember;
import commands.groupsManagement.memberManagement.FindMember;
import commands.groupsManagement.memberManagement.RemoveMember;
import org.example.Database;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private static final Map<String, Command> commands = new HashMap<>();

    static {
        //NU UOIDAT SA SCHIMBI GRADLE.BUILD CA L AI SCHIMBATTTT
        commands.put("ADD MUSEUM", new AddMuseum());
        commands.put("ADD GUIDE", new AddGuide());
        commands.put("ADD MEMBER", new AddMember());
        commands.put("REMOVE MEMBER", new RemoveMember());
        commands.put("REMOVE GUIDE", new RemoveGuide());
        commands.put("FIND MEMBER", new FindMember());
        commands.put("FIND GUIDE", new FindGuide());
        commands.put("ADD EVENT", new AddEvent());
    }

    public static void executeCommand(String command, String[] parts,
                                      String basePath, String readingFile, String outFilename, Database database) {
        Command cmd = commands.get(command);
        if (cmd != null) {
            cmd.execute(parts, basePath, readingFile, outFilename, database);
        } else {
            //checking if everything is all right
            System.err.println("UNKNOWN COMMAND: " + command);
        }
    }


}
