package parsers;

import org.example.persons.Person;

import static org.example.persons.PersonFactory.createPerson;

public class PersonParsingStrategy implements ParsingStrategy<Person> {
    @Override
    public Person parse(String[] parts) {
        String surname = parts[1];
        String name = parts[2];
        String job = parts[3];
        Integer age = Integer.parseInt(parts[4]);
        String email = parts[5];
        String school = parts[6];
        Integer yearOrExperience = Integer.parseInt(parts[7]);
        String role = parts[8];

        return createPerson(surname, name, job, email, age, yearOrExperience, role, school);
    }
}
