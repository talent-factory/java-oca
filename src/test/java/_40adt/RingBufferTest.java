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

import _40adt.RingBuffer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RingBufferTest {

    private RingBuffer<Integer> buffer;

    @BeforeEach
    public void setUp() {
        buffer = new RingBuffer<>();
    }

    @Test
    @DisplayName("Empty buffer")
    void isEmpty() {
        assertTrue(buffer.isEmpty());
    }

    @Test
    @DisplayName("Size of RingBuffer(3)")
    void sizeThree() {
        buffer = new RingBuffer<>(3);
        assertEquals(0, buffer.size());
        assertTrue(buffer.isEmpty());
    }

    @Test
    @DisplayName("Add one element to our queue")
    void addOne() {
        buffer.add(5);
        assertEquals(5, buffer.remove());
        assertTrue(buffer.isEmpty());
    }

    @Test
    @DisplayName("Add NULL element to our queue")
    void addNull() {
        assertThrows(NullPointerException.class,
                () -> buffer.add(null));
    }

    @Test
    @DisplayName("Remove from empty buffer")
    void removeEmpty() {
        buffer = new RingBuffer<>(3);
        assertNull(buffer.remove());
    }

}
