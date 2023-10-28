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
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class EmployeeTest {

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Concrete("Daniel", "Senften");
    }

    @Test
    void testEmployeeNumber() {
        assertEquals(1, employee.getEmployeeNumber());

        employee = new Concrete("Daniel", "Senften");
        assertEquals(2, employee.getEmployeeNumber());
    }

    @Test
    void testSalary() {
        employee.setSalary(1_000);
        assertEquals(1_000, employee.getSalary());

        employee.raiseSalary();
        assertEquals(2_000, employee.getSalary());
    }

    /**
     * Konkrete Hilfsklasse für die Tests.
     */
    static class Concrete extends Employee {
        public Concrete(String firstName, String lastName) {
            super(firstName, lastName);
        }

        @Override
        public void raiseSalary() {
            salary *= 2;
        }
    }
}
