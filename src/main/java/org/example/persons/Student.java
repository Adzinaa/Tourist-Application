package org.example.persons;

public class Student extends Person {
    String school;
    int studyYear;

    public Student(String surname, String name, String role, String email, Integer age, Integer studyYear, String school) {
        super(surname, name, role, email, age);
        this.school = school;
        this.studyYear = studyYear;
    }

    public String getSchool() {
        return school;
    }

    public int getStudyYear() {
        return studyYear;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public void setStudyYear(int studyYear) {
        this.studyYear = studyYear;
    }

    @Override
    public String toString() {
        return super.toString() + ", school=" + school + ", studyYear=" + studyYear;
    }
}
