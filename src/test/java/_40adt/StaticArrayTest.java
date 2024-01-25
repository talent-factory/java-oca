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

class StaticArrayTest {

    private StaticArray<String> array;

    @BeforeEach
    void setup() {
        array = new StaticArray<>(3);
    }


    @Test
    void testArraySize() {
        assertEquals(3, array.getLength());
    }

    @Test
    void testAddElements() {
        assertEquals(0, array.size());

        array.add("A");
        assertEquals(1, array.size());
        assertEquals(3, array.getLength());

        assertTrue(array.contains("A"));
        assertFalse(array.contains("B"));
    }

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
