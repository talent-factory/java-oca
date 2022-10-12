package _40adt;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.Period;

/**
 * Diese Klasse, welche eine Person repräsentiert wird für die Demonstration
 * unterschiedlicher Funktionen der Eclipse Collection verwendet.
 */
@Data
@AllArgsConstructor
public class Person {

    private final String name;
    private final LocalDate birthDate;

    /**
     * Berechnet das Alter einer Person.
     *
     * @return Alter der Person
     */
    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
