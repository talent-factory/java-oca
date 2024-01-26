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

package _40adt;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * This class represents a test class for the LinkedList data structure.
 */
class LinkedListTest {

    private final Buffer<Integer> list = new LinkedList<>();

    /**
     * Checks if the data structure is empty.
     */
    @Test
    void isEmpty() {
        assertTrue(list.isEmpty());
    }

    /**
     * Adds an empty element to the list and checks the expected exception.
     */
    @Test
    void addEmptyElement() {
        Exception exception = assertThrows(NullPointerException.class,   () -> list.add(null));
        assertEquals("Null values are not allowed.", exception.getMessage());
    }

    /**
     * Adds a new element to the data structure. Null values are not allowed.
     * <p></p>
     * This method adds a new element to the data structure. It throws an exception
     * if the provided element is null. After adding the element, it checks if the
     * data structure is empty and if it contains the added element.
     */
    @Test
    void addOneValue() {
        list.add(4711);
        assertFalse(list.isEmpty());
        assertTrue(list.contains(4711));
    }

    /**
     * Adds a set of values to the data structure and performs some checks.
     * <p>
     * This method adds a set of values to the data structure using the {@link #add} method.
     * After adding the values, it performs the following checks:
     * - It ensures that the data structure is not empty.
     * - It checks if all the added values are present in the data structure using the {@link #contains} method.
     *
     * @see Buffer#add
     * @see Buffer#isEmpty
     * @see Buffer#contains
     */
    @Test
    void addSomeValues() {
        int[] numbers = {3, 7, 95, 28, 319, 1};
        for (int number : numbers)
            list.add(number);

        assertFalse(list.isEmpty());
        checkValues(numbers);
    }

    /**
     * Diese Funktion überprüft das Vorhandensein der übergebenen Werte.
     *
     * @param numbers zu überprüfende Werte
     */
    private void checkValues(int... numbers) {
        for (int number : numbers)
            assertTrue(list.contains(number));
    }
}
