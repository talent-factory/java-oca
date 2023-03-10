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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class RingBufferTest {

    private RingBuffer<Integer> buffer;

    @BeforeEach
    public void setUp() {
        buffer = new RingBuffer<>(3);
    }

    private RingBuffer<Integer> getBufferWith(int... values) {
        buffer = new RingBuffer<>(values.length);
        for (int value : values) {
            buffer.add(value);
        }
        return buffer;
    }

    @Test
    @DisplayName("Empty buffer")
    void isEmpty() {
        assertTrue(buffer.isEmpty());
        assertEquals(3, buffer.getCapacity());
        assertEquals(0, buffer.size());
        assertEquals(0, buffer.getFront());
        assertEquals(0, buffer.getRear());
    }

    @Test
    @DisplayName("Default buffer")
    void initDefaultBufferSize() {
        buffer = new RingBuffer<>();
        assertEquals(1_000, buffer.getCapacity());
        assertEquals(0, buffer.size());
        assertTrue(buffer.isEmpty());
    }

    @Test
    @DisplayName("Add and remove one element")
    void addOneElement() {
        buffer = getBufferWith(5);
        assertEquals(0, buffer.getFront());
        assertEquals(0, buffer.getRear());

        assertEquals(5, buffer.remove());
        assertTrue(buffer.isEmpty());
        assertEquals(0, buffer.getFront());
        assertEquals(0, buffer.getRear());
    }

    @Test
    @DisplayName("Add a NULL element")
    void addNullValue() {
        assertThrows(NullPointerException.class,
                () -> buffer.add(null));
    }

    @Test
    @DisplayName("Remove one element from an empty buffer")
    void removeEmpty() {
        assertNull(buffer.remove());
    }

    @Test
    @DisplayName("Remove one element from a full buffer")
    void removeOneElementFromFullBuffer() {
        buffer = getBufferWith(1, 2, 3);

        assertEquals(3, buffer.size());
        assertEquals(3, buffer.getCapacity());

        assertEquals(1, buffer.remove());
        assertEquals(2, buffer.size());
        assertEquals(3, buffer.getCapacity());

        assertEquals(1, buffer.getFront());
        assertEquals(0, buffer.getRear());
    }

    @Test
    @DisplayName("Remove one element... and expand buffer")
    void removeOneElementAndExpandBuffer() {
        buffer = getBufferWith(1, 2, 3);
        assertEquals(1, buffer.remove());
        assertEquals(2, buffer.size());
        assertEquals(3, buffer.getCapacity());

        buffer.add(4);
        buffer.add(5);
        assertEquals(6, buffer.getCapacity());

        int i = 2;
        for (Integer integer : buffer) {
            assertEquals(i++, integer.intValue());
        }
    }

    @Test
    @DisplayName("Add too many Elements")
    void addTooManyElements() {
        buffer = getBufferWith(1, 2, 3);

        // An dieser Stelle muss die Grösse des Datenspeichers verdoppelt werden
        buffer.add(4);

        assertEquals(4, buffer.size());
        assertEquals(6, buffer.getCapacity());
    }

    @Test
    @DisplayName("Use internal Iterator class")
    void useInternalIterator() {
        buffer = getBufferWith(1, 2, 3);

        int i = 0;
        for (Integer integer : buffer) {
            assertEquals(++i, integer.intValue());
        }
    }

    @Test
    @DisplayName("Use internal Iterator with too many elements")
    void iterateOverTooManyElements() {
        buffer = getBufferWith(1, 2, 3);

        int actual;
        Iterator<Integer> iterator = buffer.iterator();
        for (int i = 1; i <= buffer.size() + 1; i++) {
            if (iterator.hasNext()) {
                actual = iterator.next();
                assertEquals(i, actual);
            } else {
                // Now we read other elements that are not present
                assertThrows(
                        NoSuchElementException.class,
                        iterator::next);
            }
        }
    }

    @Test
    void iteratorHasNext() {
        buffer = getBufferWith(1, 2, 3, 4, 5);
        assertEquals(1, buffer.remove());
        assertEquals(2, buffer.remove());
        assertEquals(3, buffer.remove());

        buffer.add(6);
        assertEquals(3, buffer.getFront());
        assertEquals(1, buffer.getRear());

        int i = 3;
        for (Integer integer : buffer) {
            assertEquals(++i, integer.intValue());
        }
    }
}
