package org.example;

public class Student extends Person {
    String school;
    int studyYear;

    public Student(String surname, String name, String role, String school, int studyYear) {
        super(surname, name, role);
//        this.school = school;
//        this.studyYear = studyYear;
    }

    public String getSchool() {
        return school;
    }

    public int getStudyYear() {
        return studyYear;
    }
}
