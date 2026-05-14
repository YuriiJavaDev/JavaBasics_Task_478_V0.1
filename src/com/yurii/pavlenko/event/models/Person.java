package com.yurii.pavlenko.event.models;

/**
 * Represents an attendee at the event.
 */
public class Person {
    private final String personName;

    public Person(String personName) {
        this.personName = personName;
    }

    public String getPersonName() {
        return personName;
    }

    @Override
    public String toString() {
        return personName;
    }
}