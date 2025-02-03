package org.example.persons;

import org.example.Observer;

public class Professor extends Person implements Observer<String> {
    int experience;
    String school;

    public Professor(String surname, String name, String role, String email, Integer age, Integer experience, String school) {
        super(surname, name, role, email, age);
        this.experience = experience;
        this.school = school;
    }

    public int getExperience() {
        return experience;
    }

    public String getSchool() {
        return school;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    @Override
    public String toString() {
        return super.toString() + ", school=" + school + ", experience=" + experience;
    }

    @Override
    public void update(String message) {
        System.out.println(message);
    }
}