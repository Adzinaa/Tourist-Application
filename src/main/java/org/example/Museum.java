package org.example;

import org.example.persons.Person;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Museum implements Subject{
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

    //for events(Observer Design Pattern)
    private List<Observer> guides = new ArrayList<>();

    public Museum (String name, Long code, Long supervisorCode, Location location) {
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
    public void registerObserver(Observer observer) {
        guides.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        guides.remove(observer);
    }

    @Override
    public void notifyObservers(String message, BufferedWriter writer) throws IOException{
        for (Observer guide : guides) {
            guide.update(message);
            writer.write(message);
            writer.newLine();
        }
    }

    public void addEvent(String organizerMessage, Group group, BufferedWriter writer) throws IOException {
        String message = "To: " + group.getGuide().getEmail() + " ## Message: " + name + " (" + code + ") " + organizerMessage;
        notifyObservers(message, writer);
    }

    @Override
    public String toString() {
        return code + ": " + name;
    }
}
