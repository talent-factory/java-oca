package length;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LengthTest {

    @Test
    @DisplayName("Length()")
    void testEmptyConstructor() {
        Length a = new Length();

        assertEquals(0.0, a.getLength());
        assertEquals(LengthUnit.METER, a.getUnit());
    }

    @Test
    @DisplayName("Length(5.0)")
    void testSimpleValue() {
        Length a = new Length(5.0);

        assertEquals(5.0, a.getLength());
        assertEquals(LengthUnit.METER, a.getUnit());
    }

    @Test
    @DisplayName("Length(5.0, LengthUnit.METER)")
    void testCompleteConstructor() {
        Length a = new Length(5.0, LengthUnit.METER);

        assertEquals(5.0, a.getLength());
        assertEquals(LengthUnit.METER, a.getUnit());
    }

    @Test
    @DisplayName("Length(6.5, LengthUnit.YARD)")
    void testAnotherUnit() {
        Length a = new Length(6.5, LengthUnit.YARD);

        assertEquals(6.5, a.getLength());
        assertEquals(LengthUnit.YARD, a.getUnit());
    }

    @Test
    @DisplayName("Compare to identical objects")
    void testIdenticalObjects() {
        Length a = new Length(6.5, LengthUnit.YARD);
        Length b = new Length(6.5, LengthUnit.YARD);

        assertEquals(a, b);
    }

    @Test
    @DisplayName("Sorted objects")
    void testSortedList() {
        Length a = new Length(6.5, LengthUnit.YARD);
        Length b = new Length(7.9, LengthUnit.METER);

        TreeSet<Length> array = new TreeSet<>();
        array.add(a);
        array.add(b);
    }

}
