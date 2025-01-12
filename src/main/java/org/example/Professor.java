package org.example;

public class Professor extends Person {
    int experience;
    String school;

    public Professor(String surname, String name, String role, int experience, String school) {
        super(surname, name, role);
//        this.experience = experience;
//        this.school = school;
    }

    public int getExperience() {
        return experience;
    }

    public String getSchool() {
        return school;
    }
}
