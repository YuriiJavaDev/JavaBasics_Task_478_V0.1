package com.yurii.pavlenko.app;

import com.yurii.pavlenko.event.comparators.PersonByNameComparator;
import com.yurii.pavlenko.event.models.Person;
import java.util.Objects;

/**
 * Main application for orchestrating the attendee registration sorting.
 */
public class EventApp {

    public static void main(String[] args) {
        // Create participants
        Person anna = new Person("Anna");
        Person bob = new Person("Bob");

        // Initialize our sorting tool
        PersonByNameComparator nameComparator = new PersonByNameComparator();

        // Perform the comparison
        // result < 0 means anna < bob
        // result > 0 means anna > bob
        // result == 0 means they are equal
        int result = Objects.compare(anna, bob, nameComparator);

        // Display the verdict with clear context
        System.out.print("Comparison Verdict: ");
        if (result < 0) {
            System.out.println(anna + " comes before " + bob);
        } else if (result > 0) {
            System.out.println(bob + " comes before " + anna);
        } else {
            System.out.println("Names match.");
        }
    }
}