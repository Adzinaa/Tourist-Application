package org.example;

import org.example.persons.Person;

public class Museum {
    String name;
    long code;
    long supervisorCode;
    Location location;

    Person manager;
    Integer foundingYear;
    String phoneNumber;
    String fax;
    String email;
    String url;
    String profile;

    public Museum(String name, Long code, Long supervisorCode, Location location) {
        this.name = name;
        this.code = code;
        this.supervisorCode = supervisorCode;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public long getCode() {
        return code;
    }

    public long getSupervisorCode() {
        return supervisorCode;
    }

    public Location getLocation() {
        return location;
    }

    public void setManager(Person manager) {
        if (manager != null) {
            this.manager = manager;
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null) {
            this.phoneNumber = phoneNumber;
        }
    }

    public void setFax(String fax) {
        if (fax != null) {
            this.fax = fax;
        }
    }

    public void setProfile(String profile) {
        if (profile != null) {
            this.profile = profile;
        }
    }

    public void setFoundingYear(String foundingYear) {
        if (foundingYear != null && !foundingYear.isEmpty()) {
            this.foundingYear = Integer.parseInt(foundingYear);
        }
    }

    public void setUrl(String url) {
        if (url != null && !url.isEmpty()) {
            this.url = url;
        }
    }

    public void setEmail(String email) {
        if (email != null && !email.isEmpty()) {
            this.email = email;
        }
    }

    @Override
    public String toString() {
        return code + ": " + name;
    }
}
