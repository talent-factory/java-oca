package _23lambda;

import org.junit.jupiter.api.Test;

import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <a href="https://de.wikipedia.org/wiki/Fibonacci-Folge">Wikipedia</a>
 */
class FibonacciTest {

    private IntUnaryOperator fib;

    {
        fib = n -> (n < 2) ? n : fib.applyAsInt(n - 1) + fib.applyAsInt(n - 2);
    }

    @Test
    void test5() {
        assertEquals(5, fib.applyAsInt(5));
    }

    @Test
    void test6() {
        assertEquals(8, fib.applyAsInt(6));
    }

    @Test
    void test7() {
        assertEquals(13, fib.applyAsInt(7));
    }

    @Test
    void test10() {
        assertEquals(55, fib.applyAsInt(10));
    }

    @Test
    void test20() {
        assertEquals(6_765, fib.applyAsInt(20));
    }

}
