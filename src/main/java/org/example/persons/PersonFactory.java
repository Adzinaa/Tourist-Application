package org.example.persons;

public class PersonFactory {
    public static Person createPerson(String surname, String name, String job, String email,
                                      Integer age, Integer yearOrExperience, String role, String school) {
        switch (job.trim().toLowerCase()) {
            case "profesor":
                return new Professor(surname, name, role, email, age, yearOrExperience, school);
            case "student":
                return new Student(surname, name, role, email, age, yearOrExperience, school);
            default:
                throw new IllegalArgumentException("Invalid job type: " + job);
        }
    }
}
