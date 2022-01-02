package math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static math.RationalNumber.ZERO;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RationalNumberTest {

    @Test
    void add() {
        assertEquals(new RationalNumber(2),
                RationalNumber.ZERO.add(new RationalNumber(2)));
        assertEquals(new RationalNumber(3),
                new RationalNumber(3).add(ZERO));
        assertEquals(new RationalNumber(3),
                new RationalNumber(1).add(new RationalNumber(2)));
        assertEquals(new RationalNumber(3),
                new RationalNumber(2)
                        .add(new RationalNumber(1)));
        assertEquals("5/6",
                new RationalNumber(1, 3)
                        .add(new RationalNumber(1, 2)).toString());
        assertEquals("1/6",
                new RationalNumber(-1, 3)
                        .add(new RationalNumber(1, 2)).toString());
        assertEquals("-1/6",
                new RationalNumber(1, 3)
                        .add(new RationalNumber(1, -2)).toString());
    }

    @Test
    void subtract() {
        assertEquals(new RationalNumber(2, 5),
                new RationalNumber(4, 5).subtract(new RationalNumber(2, 5)));
    }

    @Test
    void multiply() {
        assertEquals(new RationalNumber(2),
                new RationalNumber(1).multiply(new RationalNumber(2)));
        assertEquals("1/9",
                new RationalNumber(1, 3)
                        .multiply(new RationalNumber(1, 3))
                        .toString());
    }

    @Test
    void pow() {
        assertEquals("1",
                new RationalNumber(+1, 3)
                        .pow(0).toString());
        assertEquals("1/9",
                new RationalNumber(+1, 3)
                        .pow(2).toString());
        assertEquals("9",
                new RationalNumber(+1, 3)
                        .pow(-2).toString());
    }

    @Test
    void divide() {
        assertEquals("5/3",
                new RationalNumber(+1, 3)
                        .divide(new RationalNumber(1, 5)).toString());
        assertEquals("-14/15",
                new RationalNumber(-2, 3)
                        .divide(new RationalNumber(5, 7)).toString());
        assertEquals("-7/6",
                new RationalNumber(-1)
                        .divide(new RationalNumber(6, 7)).toString());
        assertEquals("0", ZERO.divide(new RationalNumber(6, 7)).toString());
    }

    @Test
    void abs() {
        RationalNumber expected = new RationalNumber(2, 3);
        assertEquals(expected, new RationalNumber(+2, +3).abs());
        assertEquals(expected, new RationalNumber(-2, +3).abs());
        assertEquals(expected, new RationalNumber(-2, -3).abs());
        assertEquals(expected, new RationalNumber(+2, -3).abs());
    }

    @Test
    void negate() {
        assertEquals(new RationalNumber(3, 2),
                new RationalNumber(-3, 2).negate());
        assertEquals(new RationalNumber(-3, -2),
                new RationalNumber(-3, 2).negate());
    }

    @Test
    void reciprocal() {
        assertEquals(new RationalNumber(3, 2),
                new RationalNumber(2, 3).reciprocal());
        assertEquals(new RationalNumber(2, 3),
                new RationalNumber(3, 2).reciprocal());
        assertEquals(new RationalNumber(-2, 3),
                new RationalNumber(-3, 2).reciprocal());
    }

    @Test
    @DisplayName("toString()")
    void testToString() {
        assertEquals("0", new RationalNumber(0).toString());
        assertEquals("-3", new RationalNumber(-3).toString());
        assertEquals("3", new RationalNumber(+3).toString());
        assertEquals("2/3", new RationalNumber(2, 3).toString());
        assertEquals("-2/3", new RationalNumber(-2, 3).toString());
        assertEquals("2/3", new RationalNumber(-2, -3).toString());
        assertEquals("-2/3", new RationalNumber(2, -3).toString());
        assertEquals("5", new RationalNumber(25, 5).toString());
        assertEquals("1/5", new RationalNumber(5, 25).toString());
        assertEquals("0", new RationalNumber(0, 6).toString());
    }

    @Test
    void intValue() {
        assertEquals(1, new RationalNumber(1).intValue());
        assertEquals(1, new RationalNumber(7, 7).intValue());
        assertEquals(1, new RationalNumber(8, 7).intValue());
        assertEquals(0, new RationalNumber(7, 8).intValue());
    }

    @Test
    void longValue() {
        assertEquals(1, new RationalNumber(1).longValue());
        assertEquals(1, new RationalNumber(7, 7).longValue());
        assertEquals(1, new RationalNumber(8, 7).longValue());
        assertEquals(0, new RationalNumber(7, 8).longValue());
    }

    @Test
    void floatValue() {
        assertEquals(1, new RationalNumber(1).floatValue());
        assertEquals(1, new RationalNumber(7, 7).floatValue());
        assertEquals(1.1428, new RationalNumber(8, 7).floatValue(), 0.0001);
        assertEquals(0.875, new RationalNumber(7, 8).floatValue());
    }

    @Test
    void doubleValue() {
        assertEquals(1, new RationalNumber(1).floatValue());
        assertEquals(1, new RationalNumber(7, 7).floatValue());
        assertEquals(1.1428, new RationalNumber(8, 7).floatValue(), 0.0001);
        assertEquals(0.875, new RationalNumber(7, 8).floatValue());
    }
}
