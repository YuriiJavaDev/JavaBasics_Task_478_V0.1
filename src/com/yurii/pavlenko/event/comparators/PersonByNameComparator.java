package com.yurii.pavlenko.event.comparators;

import com.yurii.pavlenko.event.models.Person;
import java.util.Comparator;

/**
 * Specialized tool to compare Person objects alphabetically.
 */
public class PersonByNameComparator implements Comparator<Person> {

    @Override
    public int compare(Person p1, Person p2) {
        // We delegate the comparison to the String class's compareTo method
        return p1.getPersonName().compareTo(p2.getPersonName());
    }
}