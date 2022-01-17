package _12recursion.exercise.pp12_2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BagTest {

    private Bag bag;

    @Test
    void isEmpty() {
        bag = new Bag();
        assertTrue(bag.isEmpty());

        bag = new Bag(1);
        assertFalse(bag.isEmpty());
    }

    @Test
    void size() {
        bag = new Bag();
        assertEquals(0, bag.size());

        bag = new Bag(1);
        assertEquals(1, bag.size());
    }

    @Test
    void add() {
        bag = new Bag(1);
        bag.add(2);
        bag.add(3);
        assertEquals(3, bag.size());
    }

    @Test
    @DisplayName("toString()")
    void testString() {
        bag = new Bag(1);
        bag.add(2);
        bag.add(3);
        assertEquals("(1,(2,(3,EMPTY)))", bag.toString());
    }
}
