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

// Verwende vollqualifizierte Namen anstelle von Importen
// für Klassen, die im selben Package sind
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProgrammerTest {

    private Programmer student;
    LocalDate date = LocalDate.parse("2000-01-01");

    @BeforeEach
    void setUp() {
        student = new Programmer("Daniel", "Senften", date);
    }

    @Test
    void testYougPerson() {
        LocalDate birthDate = LocalDate.parse("2020-01-01");
        assertThrows(AgeException.class, () -> student = new Programmer("Peter", "Müller", birthDate));
    }

    @Test
    void testAge() {
        int delta = LocalDate.now().getYear() - date.getYear();
        assertEquals(delta, student.getAge());
    }

    @Test
    void testGetFirstName() {
        assertEquals("Daniel", student.getFirstName());
    }

    @Test
    void testGetLastName() {
        assertEquals("Senften", student.getLastName());
    }

    @Test
    void testNullValues() {
        assertThrows(NullPointerException.class, () -> {
            student = new Programmer(null, "Senften");
        });
        assertThrows(NullPointerException.class, () -> {
            student = new Programmer("Daniel", null);
        });
    }

}
