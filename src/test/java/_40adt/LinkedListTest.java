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

class LinkedListTest {

    private final Buffer<Integer> list = new LinkedList<>();

    @Test
    void isEmpty() {
        assertTrue(list.isEmpty());
    }

    @Test
    void addEmptyElement() {
        Exception exception = assertThrows(NullPointerException.class,
                () -> list.add(null));
        assertEquals("Null values are not allowed.", exception.getMessage());
    }

    @Test
    void addOneValue() {
        list.add(4711);
        assertFalse(list.isEmpty());
        assertTrue(list.contains(4711));
    }

    @Test
    void addSomeValues() {
        int[] numbers = {1, 7, 1, 95, 28, 319, 2, 0};
        for (int number : numbers)
            list.add(number);

        assertFalse(list.isEmpty());
        assertTrue(list.contains(0));
        assertTrue(list.contains(1));
        assertTrue(list.contains(2));
        assertTrue(list.contains(7));
        assertTrue(list.contains(28));
        assertTrue(list.contains(95));
        assertEquals(7, list.size());
    }

}
