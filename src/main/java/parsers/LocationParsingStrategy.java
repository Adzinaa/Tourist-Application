package parsers;

import org.example.Location;

public class LocationParsingStrategy implements ParsingStrategy<Location> {
    @Override
    public Location parse(String[] parts) {
        //parsing the location's data and creating a new instance
        String country = parts[4];
        Integer sirutaCode = Integer.parseInt(parts[16]);
        String locality = parts[3];
        String adminUnit = parts[5];
        String address = parts[6];
        String latitude = parts[18];
        String longitude = parts[19];

        return new Location(country, sirutaCode, locality, adminUnit, address, latitude, longitude);
    }
}
