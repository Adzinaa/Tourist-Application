package commands;

import org.example.Database;
import org.example.Museum;
import parsers.MuseumParsingStrategy;
import parsers.ParserContext;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AddMuseum implements Command {
        @Override
        public void execute(String[] parts, String basePath, String readingFile, String outfile, Database database) {
            Path outPath = Paths.get(outfile);

            ParserContext<Museum> context = new ParserContext<>(new MuseumParsingStrategy());

            try {
                //create the museum instance and adding it to the database
                Museum museum = context.executeParsing(parts);
                database.addMuseum(museum);

                writeMuseumToFile(museum, outPath);
            } catch (IndexOutOfBoundsException | NullPointerException | NumberFormatException e) {
                    handleParsingException(parts, outPath);
            }

        }

        //writing the museum's data
        private void writeMuseumToFile(Museum museum, Path outPath) {
            try (BufferedWriter writer = getWriter(outPath)) {
                writer.write(museum.toString());
                writer.newLine();
            } catch (IOException e) {
                System.out.println("ERROR addmuseum - writeMuseumToFile");
            }
        }

        //writing the exception to file
        private void handleParsingException(String[] parts, Path outPath) {
            try (BufferedWriter writer = getWriter(outPath)) {

                String outString = String.join("|", parts);
                writer.write("Exception: Data is broken. ## (" + outString + ")");
                writer.newLine();

            } catch (IOException ex) {
                System.out.println("ERROR addmuseum - handleParsingException");
            }
        }

        private BufferedWriter getWriter(Path outPath) throws IOException {
            return Files.newBufferedWriter(outPath,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }
    }
