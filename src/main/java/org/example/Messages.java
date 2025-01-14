package org.example;

import org.example.persons.Person;

public class Messages {
    public static String GuideExistsException(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## GuideExistsException: Guide " +
                "already exists. ## (new guide: " + person.toString() + ")";
    }

    public static String GuideTypeException(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## GuideTypeException: Guide must be a professor. ## (new guide: "
                + person.toString() + ")";
    }

    public static String GroupNotExistsExceptionRemove(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## GroupNotExistsException: Group" +
                " does not exist. ## (removed member: " + person.toString() + ")";
    }

    public static String GroupNotExistsExceptionAdd(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## GroupNotExistsException: Group" +
                " does not exist. ## (new member: " + person.toString() + ")";
    }

    public static String GroupThresholdException(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## GroupThresholdException: " +
        "Group cannot have more than 10 members. ## (new member: " + person.toString() + ")";
    }

    public static String PersonNotExistsException(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## PersonNotExistsException: " +
                "Person was not found in the group. ## ("+ person.toString() + ")";
    }

    public static String RemoveMember(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## removed member: " + person.toString();
    }

    public static String RemoveGuide(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## removed guide: " + person.toString();
    }

    public static String AddMember(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## new member: " + person.toString();
    }

    public static String AddGuide(Integer museumCode, String timeTable, Person person) {
        return museumCode + " ## " + timeTable + " ## new guide: " + person.toString();
    }
}
