package org.example;

public class Location {
    private String county;
    private Integer sirutaCode;

    private String locality;
    private String adminUnit;
    private String address;
    private Integer latitude;
    private Integer longitude;

    public Location(String county, Integer sirutaCode, String locality,
                    String adminUnit, String address, String latitude, String longitude) {
        this.county = county;
        this.sirutaCode = sirutaCode;
        this.locality = locality;
        this.adminUnit = adminUnit;
        this.address = address;
        this.latitude = parseLatitude(latitude);
        this.longitude = parseLongitude(longitude);
    }

    //parsing the longitude and latitude for betterhandling of the data
    public Integer parseLatitude(String latitude) {
        if(latitude != null) {
            latitude = latitude.replace(",", "");
            this.latitude = Integer.valueOf(latitude.trim());
        }
        return this.latitude;
    }

    public Integer parseLongitude(String longitude) {
        if(longitude != null) {
            longitude = longitude.replace(",", "");
            this.longitude = Integer.valueOf(longitude.trim());
        }
        return this.longitude;
    }
}