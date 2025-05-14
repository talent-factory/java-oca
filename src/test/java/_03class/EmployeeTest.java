/*
 * Released under MIT License
 *
 * Copyright (©) 2025. Daniel Senften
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

package _03class;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    private Employee employee;

    @BeforeEach
    void setUp() {
        // Initialisiere ein Employee-Objekt vor jedem Test
        employee = new Employee();
    }

    @Test
    void testMultipleEmployees() {
        // employee wurde bereits in setUp() initialisiert
        // Prüfe, ob die Mitarbeiternummer korrekt gesetzt wurde
        assertEquals(1, employee.getEmployeeNumber(), "Die erste Mitarbeiternummer sollte 1 sein");
        
        // Erzeuge einen zweiten Mitarbeiter
        Employee employee2 = new Employee();
        assertEquals(2, employee2.getEmployeeNumber(), "Die zweite Mitarbeiternummer sollte 2 sein");
        
        // Vergleiche die beiden Mitarbeiter
        assertNotEquals(employee.getEmployeeNumber(), employee2.getEmployeeNumber(), 
                "Die Mitarbeiternummern sollten unterschiedlich sein");
    }

}
