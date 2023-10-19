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

import lombok.Data;
import lombok.NonNull;

import java.time.LocalDate;

@Data
@SuppressWarnings("all")
public abstract class Person implements Comparable<Person> {

    private static final int MIN_AGE = 18;

    private String lastName;
    private String firstName;
    private LocalDate birthDate;

    protected Person(@NonNull String firstName, @NonNull String lastName, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;

        setBirthDate(birthDate);
    }


    /**
     * Setzen des Geburtsdatums, wobei die Person mindestens {@code MIN_AGE} Jahre
     * alt sein muss.
     *
     * @param birthDate zu setzendes Geburtsdatum
     * @throws AgeException falls das Mindestalter nicht gegeben ist
     */
    public void setBirthDate(LocalDate birthDate) {
        if (birthDate != null && !birthDate.isBefore(LocalDate.now().minusYears(MIN_AGE))) {
            throw new AgeException();
        }
        this.birthDate = birthDate;
    }

    /**
     * Liefert das Alter der Person.
     *
     * @return Alter der Person
     */
    public int getAge() {
        return LocalDate.now().getYear() - birthDate.getYear();
    }


    @Override
    public int compareTo(Person that) {
        int lastNameComparison = this.lastName.compareTo(that.lastName);
        if (lastNameComparison != 0) {
            return lastNameComparison < 0 ? -1 : 1;
        }

        int firstNameComparison = this.firstName.compareTo(that.firstName);
        if (firstNameComparison != 0) {
            return firstNameComparison < 0 ? -1 : 1;
        }

        return this.birthDate.compareTo(that.birthDate);
    }
}
