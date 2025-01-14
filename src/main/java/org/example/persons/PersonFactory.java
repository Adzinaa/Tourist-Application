package org.example.persons;

public class PersonFactory {
    public static Person createPerson(String surname, String name, String job, String email,
                                         Integer age, Integer yearOrExperience, String role, String school) {
        if (job.equalsIgnoreCase("profesor")) {
            return new Professor(surname, name, role, email, age, yearOrExperience, school);
        } else if (job.equalsIgnoreCase("student")) {
            return new Student(surname, name, role, email, age, yearOrExperience, school);
        } else {
            System.out.println("Invalid role");
        }
        return null;
    }
}
