package org.example;

public class PersonFactory {
    public static Person createPerson(String surname, String name, String role) {
        if (role.equalsIgnoreCase("Professor")) {
            return new Professor(surname, name, role);
        } else if (role.equalsIgnoreCase("Student")) {
            return new Student(surname, name, role);
        } else {
            throw new IllegalArgumentException("Invalid role: " + role);
        }
    }
}
