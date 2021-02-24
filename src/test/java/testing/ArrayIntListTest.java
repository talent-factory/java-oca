package testing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayIntListTest {

    private ArrayList<Integer> list;

    @BeforeEach
    public void setUp() {
        list = new ArrayList<>();
    }

    @AfterEach
    public void tearDown() {
        list = null;
    }
    
    @Test
    @DisplayName("add(-9)")
    public void testAdd1() {
        list.add(-9);
        assertEquals(-9, list.get(0));
    }

    @Test
    public void test_add_get() {
        list.add(42);
        list.add(-3);
        list.add(15);

        assertEquals(42, list.get(0));
        assertEquals(-3, list.get(1));
        assertEquals(15, list.get(2));
    }

    @Test
    public void testIsEmpty() {
        assertTrue(list.isEmpty());
        list.add(123);
        assertFalse(list.isEmpty());
        list.remove(0);
        assertTrue(list.isEmpty());
    }

}
