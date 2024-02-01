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

import static org.junit.jupiter.api.Assertions.*;

class SortedStaticArrayTest {

    private SortedStaticArray<String> array;

    /**
     * Sets up the test environment before each test method.
     * It initializes a new instance of the StaticArray class with an initial size of 3.
     */
    @BeforeEach
    void setup() {
        array = new SortedStaticArray<>();
    }

    /**
     * Tests the functionality of the {@code testMultipleElements} method in the {@code StaticArrayTest} class.
     * This method checks if the elements are added and removed correctly from the StaticArray.
     * It also checks if the size and content of the array are updated correctly.
     */
    @Test
    void testMultipleElements() {
        String[] strings = {"A", "C", "B", "X", "Y", "D"};
        for (String element : strings) {
            array.add(element);
        }

        String[] expected = {"A", "B", "C", "D", "X", "Y"};
        for (String element : expected) {
            String string = array.remove();
            assertEquals(element, string);
        }

        assertFalse(array.contains("B"));
        assertEquals(0, array.size());
    }
}
