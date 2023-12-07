package _23lambda;

import org.junit.jupiter.api.Test;

import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <a href="https://de.wikipedia.org/wiki/Fakultät_(Mathematik)">Wikipedia</a>
 */
class FactorialTest {

    private IntUnaryOperator factorial;

    {
        factorial = n -> n == 0 ? 1 : n * factorial.applyAsInt(n - 1);
    }

    @Test
    void test5() {
        assertEquals(120, factorial.applyAsInt(5));
    }

    @Test
    void test10() {
        assertEquals(3_628_800, factorial.applyAsInt(10));
    }

}
