package testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathTest extends SystemOutTest {

    @Test
    void add() {
        assertEquals(10, Math.add(5, 5));
        assertEquals(5, Math.add(5, null));
        assertEquals(5, Math.add(null, 5));
        assertEquals(0, Math.add(null, null));
    }

    @Test
    public void testSystemOut() {
        Math.printString();
        assertEquals("abc", out.toString());
    }
}
