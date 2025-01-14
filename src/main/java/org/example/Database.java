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
            databaseInstance = new Database();
        }
        return databaseInstance;
    }

    public static synchronized void resetInstance() {
        databaseInstance = null;
    }

    public void addMuseum(Museum museum) {
        museums.add(museum);
    }

    // Metodă pentru a adăuga o colecție de muzee
    public void addMuseums(Set<Museum> museumsCollection) {
        museums.addAll(museumsCollection);
    }

    // Metodă pentru a adăuga un singur grup turistic
    public void addGroup(Group group) {
        groups.add(group);
    }

    // Metodă pentru a adăuga o colecție de grupuri turistice
    public void addGroups(Set<Group> groupsCollection) {
        groups.addAll(groupsCollection);
    }

    // Metodă pentru a obține toate muzeele
    public Set<Museum> getMuseums() {
        return museums;
    }

    public Set<Group> getGroups() {
        return groups;
    }

}
