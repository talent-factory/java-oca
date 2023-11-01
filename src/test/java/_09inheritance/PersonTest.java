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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    private Person person;

    @BeforeEach
    void setUp() {
        person = new Concrete("Daniel", "Senften");
    }

    @Test
    @DisplayName("Überprüfen des Geburtsdatums")
    void getAge() {
        LocalDate birthdate = LocalDate.now().minusYears(23);
        person.setBirthDate(birthdate);
        assertEquals(23, person.getAge());
    }

    @Test
    @DisplayName("Geburtstatum ist nicht definiert")
    void testUndefinedBirthDate() {
        assertThrows(IllegalStateException.class, () -> person.getAge());
    }

    @Test
    @DisplayName("Testen aller Eigenschaften")
    void testAllProperties() {
        assertEquals("Daniel", person.getFirstName());
        assertEquals("Senften", person.getLastName());
    }

    @Test
    @DisplayName("Vergleich der Person")
    void testEquals() {
        Person person2 = new Concrete("Daniel", "Senften");
        assertEquals(person, person2);
    }

    @Test
    @DisplayName("Test der Sortierreihenfolge")
    void testCompareTo() {

        // ..ohne Geburtsdatum
        Person person2 = new Concrete("Daniel", "Senften");
        assertEquals(0, person.compareTo(person2));

        //..mit Geburtsdatum
        LocalDate birthdate = LocalDate.now().minusYears(24);
        person.setBirthDate(birthdate);
        birthdate = LocalDate.now().minusYears(23);
        person2.setBirthDate(birthdate);
        assertTrue(person.compareTo(person2) < 1);
    }

    /**
     * Konkrete Hilfsklasse für die Tests.
     */
    static class Concrete extends Person {
        public Concrete(String firstName, String lastName) {
            super(firstName, lastName);
        }
    }
}
