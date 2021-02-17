package testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathTest {

    @Test
    void add() {
        assertEquals(10, Math.add(5, 5)) ;
        assertEquals(5, Math.add(5, null)) ;
        assertEquals(5, Math.add(null, 5)) ;
        assertEquals(0, Math.add(null, null)) ;
    }
}
