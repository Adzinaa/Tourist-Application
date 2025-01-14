package org.example.persons;

public class Person {
    String surname;
    String name;
    String role;
    int age;
    String email;

    public Person(String surname, String name, String role, String email, int age) {
        this.surname = surname;
        this.name = name;
        this.role = role;
        this.email = email;
        this.age = age;
    }

    public String getSurname() {
        return surname;
    }
    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }
    public int getAge() {
        return age;
    }
    public String getEmail() {
        return email;
    }

    public void setAge(String age) {
        if(age != null) {
            this.age = Integer.parseInt(age.trim());
        }
    }

    public void setEmail(String email) {
        if(email != null) {
            this.email = email;
        }
    }

    //to find a member
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        Person person = (Person) obj;
        return surname.equals(person.surname) &&
                name.equals(person.name) &&
                role.equals(person.role);
    }

    @Override
    public String toString() {
        return "surname=" + surname
                + ", name=" + name
                + ", role=" + role
                + ", age=" + age
                + ", email=" + (email != "" ? email : "null");
    }


}
