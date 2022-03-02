package adt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    private Stack<Integer> stack;

    @BeforeEach
    void setUp() {
        stack = new Stack<>();
    }

    @Test
    void add() {
        stack.add(1);
        assertEquals(1, stack.size());
    }

    @Test
    void remove() {
        assertNull(stack.remove());

        stack.add(1);
        assertEquals(1, stack.remove());
    }

    @Test
    void addMultipleValues() {
        List<Integer> values = Arrays.asList(1, 3, 5, 7, 9, 11);
        for (int value : values)
            stack.add(value);

        int current = values.size() - 1;
        for (int value : stack)
            // each loop will remove one value
            assertEquals(values.get(current--), value);
        assertTrue(stack.isEmpty());
    }

    @Test
    void contains() {
    }

    @Test
    void size() {
    }

    @Test
    void isEmpty() {
    }
}
