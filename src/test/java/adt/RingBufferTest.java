package adt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RingBufferTest {

    private RingBuffer buffer;

    @BeforeEach
    public void setUp() {
        buffer = new RingBuffer();
    }

    @Test
    @DisplayName("Empty buffer")
    public void isEmpty() {
        assertTrue(buffer.isEmpty());
    }

    @Test
    @DisplayName("Size of default RingBuffer")
    public void size() {
        assertEquals(1_000, buffer.size());
    }

    @Test
    @DisplayName("Size of RingBuffer(3)")
    public void sizeThree() {
        buffer = new RingBuffer(3);
        assertEquals(3, buffer.size());
    }

    @Test
    @DisplayName("Add one element to our queue")
    public void addOne() {
        buffer.add(5);
        assertEquals(5, buffer.remove());
        assertTrue(buffer.isEmpty());
    }

    @Test
    @DisplayName("Add NULL element to our queue")
    public void addNull() {
        //noinspection ConstantConditions
        assertThrows(NullPointerException.class,
                () -> buffer.add(null));
    }

    @Test
    @DisplayName("Remove from empty buffer")
    public void removeEmpty() {
        buffer = new RingBuffer(3);
        assertNull(buffer.remove());
    }

    @Test
    @DisplayName("Max entries added")
    public void addMultipleEntries() {
        int SIZE = 300;
        buffer = new RingBuffer(SIZE);
        for (int i = 0; i < SIZE; i++) {
            assertTrue(buffer.add(1));
        }
        assertFalse(buffer.add(1));
    }

}
