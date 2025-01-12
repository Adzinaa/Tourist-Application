package org.example;

public class Location {
    private String county;
    private Integer sirutaCode;

    private String locality;
    private String adminUnit;
    private String address;
    private Integer latitude;
    private Integer longitude;

    public Location(String county, Integer sirutaCode) {
        this.county = county;
        this.sirutaCode = sirutaCode;
    }

    // Getters
    public String getCounty() {
        return county;
    }

    public Integer getSirutaCode() {
        return sirutaCode;
    }

    public String getLocality() {
        return locality;
    }

    public String getAdminUnit() {
        return adminUnit;
    }

    public String getAddress() {
        return address;
    }

    public Integer getLatitude() {
        return latitude;
    }

    public Integer getLongitude() {
        return longitude;
    }

    public void setLocality(String locality) {
        if(locality != null)
            this.locality = locality;
    }

    public void setAdminUnit(String adminUnit) {
        if(adminUnit != null)
            this.adminUnit = adminUnit;
    }

    public void setAddress(String address) {
        if(address != null)
            this.address = address;
    }

    public void setLatitude(String latitude) {
        if(latitude != null) {
            latitude = latitude.replace(",", "");
            this.latitude = Integer.valueOf(latitude.trim());
        }
    }

    public void setLongitude(String longitude) {
        if(longitude != null) {
            longitude = longitude.replace(",", "");
            this.longitude = Integer.valueOf(longitude.trim());
        }
    }
}