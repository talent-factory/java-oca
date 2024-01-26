/*
 * Released under MIT License
 *
 * Copyright (©) 2024. Daniel Senften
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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Class representing a test suite for the StaticArray class.
 */
class StaticArrayTest {

    private StaticArray<String> array;

    /**
     * Sets up the test environment before each test method.
     * It initializes a new instance of the StaticArray class with an initial size of 3.
     */
    @BeforeEach
    void setup() {
        array = new StaticArray<>(3);
    }


    /**
     * Tests the functionality of the {@code getLength} method in the {@code StaticArray} class.
     * This method checks if the length of the array returned by the {@code getLength} method
     * is equal to the expected length.
     */
    @Test
    void testArraySize() {
        assertEquals(3, array.getLength());
    }

    /**
     * Tests the functionality of the {@code add} method in the {@code StaticArray} class.
     * This method checks if the size and length of the array are updated correctly after adding elements,
     * and if the added elements are present in the array.
     */
    @Test
    void testAddElements() {
        assertEquals(0, array.size());

        array.add("A");
        assertEquals(1, array.size());
        assertEquals(3, array.getLength());

        assertTrue(array.contains("A"));
        assertFalse(array.contains("B"));
    }

    /**
     * Tests the functionality of the {@code testMultipleElements} method in the {@code StaticArrayTest} class.
     * This method checks if the elements are added and removed correctly from the StaticArray.
     * It also checks if the size and content of the array are updated correctly.
     */
    @Test
    void testMultipleElements() {
        String[] strings = {"A", "B", "C"};
        for (String element : strings) {
            array.add(element);
        }

        for (String element : strings) {
            String string = array.remove();
            assertEquals(element, string);
        }

        assertFalse(array.contains("B"));
        assertEquals(0, array.size());
    }

    /**
     * Tests the functionality of the {@code testRemoveElements} method in the {@code StaticArrayTest} class.
     * This method tests the removal of elements from the {@code StaticArray} instance.
     * It adds elements to the array using the {@code addAll} method, removes an element at a specified position,
     * and then removes the remaining elements from the array using the {@code remove} method.
     * It also checks if the size of the array is updated correctly after each removal.
     */
    @Test
    void testRemoveElements() {
        Collection<String> elements = List.of("A", "B", "C", "D");

        array.addAll(elements);

        assertEquals("B", array.remove(1));
        assertEquals(3, array.size());

        String[] newList = {"A", "C", "D"};
        for (String element : newList) {
            String string = array.remove();
            assertEquals(element, string);
        }

        assertEquals(0, array.size());
    }

}
