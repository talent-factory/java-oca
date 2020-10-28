package ch03;

import lombok.Data;
import org.jetbrains.annotations.NotNull;

@Data
public class Person {

    // Eigenschaften
    @NotNull
    private String firstName = "Daniel";
    @NotNull
    private String lastName = "Senften";

    public Person() {
    }

    public Person(@NotNull String firstName, @NotNull String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
