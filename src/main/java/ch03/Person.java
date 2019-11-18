package ch03;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Person {

    // Eigenschaften
    private String firstName = "Daniel";
    private String lastName = "Senften";

    public Person() {
    }

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
