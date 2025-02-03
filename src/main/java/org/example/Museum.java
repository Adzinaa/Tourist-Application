package org.example;

import org.example.persons.Person;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Museum implements Subject<String>{
    String name;
    long code;
    long supervisorCode;
    Location location;

    Integer foundingYear;
    String phoneNumber;
    String fax;
    String email;
    String url;

    //for events(Observer Design Pattern)
    private List<Observer> guides = new ArrayList<>();

    public Museum(String name, long code, long supervisorCode, Location location,
                  String phoneNumber, String fax, String foundingYear,
                  String url, String email) {
        this.name = name;
        this.code = code;
        this.supervisorCode = supervisorCode;
        this.location = location;
        this.phoneNumber = phoneNumber;
        this.fax = fax;
        this.foundingYear = parseFoundingYear(foundingYear);
        this.url = url;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public long getCode() {
        return code;
    }

    public Integer parseFoundingYear(String foundingYear) {
        if (foundingYear != null && !foundingYear.isEmpty()) {
            this.foundingYear = Integer.parseInt(foundingYear);
        }
        return this.foundingYear;
    }

    //for events management to notify the guides

    //new guide to give the notification
    @Override
    public void registerObserver(Observer observer) {
        guides.add(observer);
    }

    //remove the guide from the list of notifications
    @Override
    public void removeObserver(Observer observer) {
        guides.remove(observer);
    }

    //for all the guides to get the notifications
    @Override
    public void notifyObservers(String message, BufferedWriter writer) throws IOException{
        for (Observer guide : guides) {
            guide.update(message);
            writer.write(message);
            writer.newLine();
        }
    }

    public void addEvent(String organizerMessage, Group group, BufferedWriter writer) throws IOException {
        String message = String.format("To: %s ## Message: %s (%d) %s",
                group.getGuide().getEmail(), name, code, organizerMessage);

        notifyObservers(message, writer);
    }

    @Override
    public String toString() {
        return code + ": " + name;
    }
}
