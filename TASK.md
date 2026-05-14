### You're a meticulous event planner, and your current task is to sort the attendee list alphabetically for registration. While you could compare strings directly, you want to use a more robust way to compare your attendee objects.

#### - Start by creating a Person class that will simply hold one piece of information: their personName (a string value). Next, you'll need a specialized comparison tool. Create a comparator that knows exactly how to alphabetize Person objects based solely on their personName.

#### - Now imagine two attendees arrive: you'll call one "Anna" and the other "Bob." Create two Person objects to represent them. With your robust comparator in hand, use the Objects.compare utility to have "Anna" and "Bob" duel alphabetically. Based on the result of this comparison, display a clear verdict: if "Anna" comes before "Bob" alphabetically, announce **Anna comes before Bob**. If "Bob" takes precedence, state "Bob comes before Anna." And, in the rare case that their names are the same (perhaps a typo!), state "Names match." This demonstrates your system's ability to accurately order event participants.

```java

import java.util.Comparator;
import java.util.Objects;

public class EventApp {

    public static void main(String[] args) {
        // Create two participants
        Person anna = new Person("Anna");
        Person bob = new Person("Bob");

        // Create a comparator by name
        PersonByNameComparator comparator = new PersonByNameComparator();

        // Compare using Objects.compare, passing a comparator
        int result = Objects.compare(anna, bob, comparator);

        // Print the comparison result
        if (result < 0) {
            System.out.println("Anna goes before Bob");
        } else if (result > 0) {
            System.out.println("Bob goes before Anna");
        } else {
            System.out.println("The names match");
        }
    }
}
```
