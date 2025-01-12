package commands;

import org.example.Database;
import org.example.Location;
import org.example.Museum;
import org.example.Person;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AddMuseum implements Command {
        @Override
        public void execute(String[] parts, String basePath, String readingFile, String outfile) {
            //trb sa fac un parser
            //Database database = Database.getInstance();

            long code = Long.parseLong(parts[1]);
            String name = parts[2];
            long supervisorCode = Long.parseLong(parts[14]);

            //for location
            String country = parts[4];//judet =>country????
            Integer sirutaCode = Integer.parseInt(parts[16]);
            Location location = new Location(country, sirutaCode);
            location.setLocality(parts[3]);
            location.setAdminUnit(parts[5]);
            location.setAddress(parts[6]);
            //nimic pt cod postal deocamdata parts[7]
            location.setLatitude(parts[18]);
            location.setLongitude(parts[19]);

            Museum museum = new Museum(name, code, supervisorCode, location);
            museum.setPhoneNumber(parts[8]);
            museum.setFax(parts[9]);
            museum.setFoundingYear(parts[10]);
            museum.setUrl(parts[11]);
            museum.setEmail(parts[12]);
            //am nume director parts[13] dar nu stiu ce sa fac cu el
            //institutie coordonatoare parts[14]
            //profil principal parts[15]
            //String filePath = basePath + "/" + readingFile;
            String outFilePath = outfile;
            System.out.println(outFilePath);

            Path outPath = Paths.get(outFilePath);

            try (BufferedWriter writer = Files.newBufferedWriter(outPath,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write(museum.toString());
                writer.newLine();
            } catch (IOException e) {
                System.out.println("BUBA");
            }
        }
    }
