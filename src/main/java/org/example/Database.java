package org.example;

import java.util.HashSet;
import java.util.Set;

public class Database {
    //trb sa fol singleton

    private static Database databaseInstance;

    private Set<Museum> museums;
    private Set<Group> groups;

    protected Database() {
        museums = new HashSet<>();
        groups = new HashSet<>();
    }

    //for singletone
    public static synchronized Database getInstance() {
        if (databaseInstance == null) {
            //no database=> we create one
            databaseInstance = new Database();
        }
        return databaseInstance;
    }

    //for every new test a new instance
    public static synchronized void resetInstance() {
        databaseInstance = null;
    }

    public void addMuseum(Museum museum) {
        museums.add(museum);
    }

    public void addMuseums(Set<Museum> museumsCollection) {
        museums.addAll(museumsCollection);
    }

    public void addGroup(Group group) {
        groups.add(group);
    }

    public void addGroups(Set<Group> groupsCollection) {
        groups.addAll(groupsCollection);
    }

    public Set<Museum> getMuseums() {
        return museums;
    }

    public Set<Group> getGroups() {
        return groups;
    }

    public Museum getMuseumByCode(long code) {
        return museums.stream()
                .filter(museum -> museum.getCode() == code)
                .findFirst()
                .orElse(null);
    }

    public Group getGroupByMuseumCode(Integer museumCode) {
        return groups.stream()
                .filter(group -> group.getMuseumCode().equals(museumCode))
                .findFirst()
                .orElse(null);
    }

}
