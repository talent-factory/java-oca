/*
 * Released under MIT License
 *
 * Copyright (©) 2023 Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package _09inheritance;

import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDate;

@Data
@Builder
@SuppressWarnings("all")
public class Person implements Comparable<Person> {

    private static final int MIN_AGE = 18;

    private String lastName;
    private String firstName;
    private LocalDate birthDate;

    // Wird ausschliesslich durch Lombok verwendet
    protected Person() {
    }

    /**
     * Es ist möglich eine Person Geburtsdatum zu instanziieren. Abfragen wie
     * {@link #getAge()} werden in diesem Fall in einer {@link IllegalStateException}
     * enden.
     *
     * @param firstName Vorname der Person
     * @param lastName  Nachname der Person
     */
    protected Person(@NonNull String firstName, @NonNull String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Creates a new instance of Person with the given first name, last name, and birth date.
     *
     * @param firstName Vorname der Person
     * @param lastName  Nachname der Person
     * @param birthDate Geburtdatum
     */
    protected Person(@NonNull String firstName, @NonNull String lastName, @NonNull LocalDate birthDate) {
        this(firstName, lastName);
        setBirthDate(birthDate);
    }


    /**
     * Setzen des Geburtsdatums, wobei die Person mindestens {@code MIN_AGE} Jahre
     * alt sein muss.
     *
     * @param birthDate zu setzendes Geburtsdatum
     * @throws AgeException falls das Mindestalter nicht gegeben ist
     */
    public void setBirthDate(@NonNull LocalDate birthDate) {
        int age = LocalDate.now().getYear() - birthDate.getYear();
        if (age < MIN_AGE) {
            throw new AgeException("Die Person ist zu jung: " + age + " [" + MIN_AGE + "]");
        }
        this.birthDate = birthDate;
    }

    /**
     * Liefert das Alter der Person, falls das Geburtsdatum vorgängig angegeben wurde.
     * Andernfalls wird eine {@link IllegalStateException} ausgegeben.
     *
     * @return Alter der Person
     */
    public int getAge() {
        if (birthDate == null) {
            throw new IllegalStateException("Geburtsdatum ist nicht definiert.");
        }
        return LocalDate.now().getYear() - birthDate.getYear();
    }


    @Override
    public int compareTo(Person that) {
        int lastNameComparison = lastName.compareTo(that.lastName);
        if (lastNameComparison != 0) {
            return lastNameComparison < 0 ? -1 : 1;
        }

        int firstNameComparison = firstName.compareTo(that.firstName);
        if (firstNameComparison != 0) {
            return firstNameComparison < 0 ? -1 : 1;
        }

        // Falls das Geburtsdatum (noch) nicht definiert ist, dann
        // sind die Personen identisch.
        return birthDate == null ? 0 : birthDate.compareTo(that.birthDate);
    }
}
