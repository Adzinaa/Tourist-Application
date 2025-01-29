package parsers;

import org.example.Location;
import org.example.Museum;

public class MuseumParsingStrategy implements ParsingStrategy {
    private LocationParsingStrategy locationParsingStrategy = new LocationParsingStrategy();

    @Override
    public Museum parse(String[] parts) {
        //for the location
        Location location = locationParsingStrategy.parse(parts);

        //for the museum
        long code = Long.parseLong(parts[1]);
        String name = parts[2];
        long supervisorCode = Long.parseLong(parts[14]);
        String phoneNumber = parts[8];
        String fax = parts[9];
        String foundigYear = parts[10];
        String URL = parts[11];
        String email = parts[12];

        return new Museum(name, code, supervisorCode, location, phoneNumber, fax, foundigYear, URL, email);
    }
}
