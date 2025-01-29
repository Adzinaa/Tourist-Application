package org.example;

import org.example.persons.Person;
import org.example.persons.Professor;

import java.util.ArrayList;
import java.util.List;

public class Group {
    List<Person> members;
    Professor guide;
    Integer museumCode;
    String timetable;

    public Group(Integer museumCode, String timetable) {
        this.members = new ArrayList<>();
        this.museumCode = museumCode;
        this.timetable = timetable;
    }

    public List<Person> getMembers() {
        return members;
    }

    public Integer getMuseumCode() {
        return museumCode;
    }

    public String getTimetable() {
        return timetable;
    }

    public void addGuide(Professor guide, Museum museum) {
        this.guide = guide;
        //new guide to notify
        if(museum != null)
            museum.registerObserver(guide);
    }

    public Professor getGuide() {
        return guide;
    }

    public void addMember(Person member) {
        this.members.add(member);
    }

    public void removeMember(Person member) {
        this.members.remove(member);
    }

    public void resetGuide(Museum museum) {
        //removing the guide to not notify it
        if(museum != null)
            museum.removeObserver(this.guide);
        this.guide = null;
    }

    public int getGroupSize() {
        return members.size();
    }

}
