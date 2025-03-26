/*
 * Released under MIT License
 *
 * Copyright (©) 2025. Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package _03class.length;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests für die Length-Klasse.
 */
class LengthTest {

    @Test
    @DisplayName("Testet die Darstellung eines Objekts")
    void testStrinRepresentation() {
        Length length = Length.ofMeters(5.0);

        assertThat(length.getValue(), is(5.0));
        assertThat(length.getUnit(), is(LengthUnit.METER));
        assertThat(length.toString(), is("5.0 m"));
    }

    @Test
    @DisplayName("Test Erstellung und Getter")
    void testCreationAndGetters() {
        Length length = new Length(5.0, LengthUnit.METER);

        assertThat(length.getValue(), is(5.0));
        assertThat(length.getUnit(), is(LengthUnit.METER));
    }

    @Test
    @DisplayName("Test Umrechnung zwischen Einheiten")
    void testConversion() {
        Length meters = new Length(1.0, LengthUnit.METER);
        Length centimeters = meters.to(LengthUnit.CENTIMETER);

        assertThat(centimeters.getValue(), is(closeTo(100.0, 0.001)));
        assertThat(centimeters.getUnit(), is(LengthUnit.CENTIMETER));

        Length inches = new Length(10.0, LengthUnit.INCH);
        Length millimeters = inches.to(LengthUnit.MILLIMETER);

        assertThat(millimeters.getValue(), is(closeTo(254.0, 0.001)));
        assertThat(millimeters.getUnit(), is(LengthUnit.MILLIMETER));
    }

    @Test
    @DisplayName("Test Addition von Längen")
    void testAddition() {
        Length meters = new Length(1.0, LengthUnit.METER);
        Length centimeters = new Length(50.0, LengthUnit.CENTIMETER);

        Length sum = meters.add(centimeters);

        assertThat(sum.getValue(), is(closeTo(1.5, 0.001)));
        assertThat(sum.getUnit(), is(LengthUnit.METER));

        // Addition mit einer anderen Ergebniseinheit
        Length sumInCm = centimeters.add(meters);

        assertThat(sumInCm.getValue(), is(closeTo(150.0, 0.001)));
        assertThat(sumInCm.getUnit(), is(LengthUnit.CENTIMETER));
    }

    @Test
    @DisplayName("Test Subtraktion von Längen")
    void testSubtraction() {
        Length meters = new Length(1.0, LengthUnit.METER);
        Length centimeters = new Length(50.0, LengthUnit.CENTIMETER);

        Length difference = meters.subtract(centimeters);

        assertThat(difference.getValue(), is(closeTo(0.5, 0.001)));
        assertThat(difference.getUnit(), is(LengthUnit.METER));

        // Subtraktion mit einer anderen Ergebniseinheit
        Length differenceInCm = centimeters.subtract(meters);

        assertThat(differenceInCm.getValue(), is(closeTo(-50.0, 0.001)));
        assertThat(differenceInCm.getUnit(), is(LengthUnit.CENTIMETER));
    }

    @Test
    @DisplayName("Test Multiplikation mit Skalar")
    void testMultiplication() {
        Length meters = new Length(2.5, LengthUnit.METER);
        Length result = meters.multiply(3.0);

        assertThat(result.getValue(), is(closeTo(7.5, 0.001)));
        assertThat(result.getUnit(), is(LengthUnit.METER));
    }

    @Test
    @DisplayName("Test Division durch Skalar")
    void testDivision() {
        Length meters = new Length(10.0, LengthUnit.METER);
        Length result = meters.divide(4.0);

        assertThat(result.getValue(), is(closeTo(2.5, 0.001)));
        assertThat(result.getUnit(), is(LengthUnit.METER));

        // Test Division durch Null
        assertThrows(IllegalArgumentException.class, () -> {
            meters.divide(0.0);
        });
    }

    @Test
    @DisplayName("Test Gleichheit von Längen")
    void testEquality() {
        Length length1 = new Length(1.0, LengthUnit.METER);
        Length length2 = new Length(100.0, LengthUnit.CENTIMETER);
        Length length3 = new Length(1.1, LengthUnit.METER);

        assertThat(length1, is(equalTo(length2)));
        assertThat(length1, is(not(equalTo(length3))));
    }

    @Test
    @DisplayName("Test toString Methode")
    void testToString() {
        Length length = new Length(5.0, LengthUnit.METER);

        assertThat(length.toString(), is("5.0 meter"));
    }

    @Test
    @DisplayName("Test max und min Methoden")
    void testMaxAndMin() {
        Length length1 = new Length(1.0, LengthUnit.METER);
        Length length2 = new Length(200.0, LengthUnit.CENTIMETER);

        Length max = length1.max(length2);
        Length min = length1.min(length2);

        assertThat(max, is(equalTo(length2)));
        assertThat(min, is(equalTo(length1)));
    }

    @Test
    @DisplayName("Test Absolutwert")
    void testAbs() {
        Length negative = new Length(-5.0, LengthUnit.METER);
        Length positive = negative.abs();

        assertThat(positive.getValue(), is(5.0));
        assertThat(positive.getUnit(), is(LengthUnit.METER));
    }

    @ParameterizedTest
    @CsvSource({
            "1.0, METER, 3.0, FOOT, 1.9144",
            "1.2, METER, 3.4, MILLIMETER, 1.2034",
            "5.0, INCH, 10.0, CENTIMETER, 8.937",
            "1.0, KILOMETER, 500.0, METER, 1.5"
    })
    @DisplayName("Test Addition mit verschiedenen Einheiten")
    void testParameterizedAddition(double value1, String unit1, double value2, String unit2, double expectedResult) {
        Length length1 = new Length(value1, LengthUnit.valueOf(unit1));
        Length length2 = new Length(value2, LengthUnit.valueOf(unit2));

        Length result = length1.add(length2);

        assertThat(result.getValue(), is(closeTo(expectedResult, 0.001)));
        assertThat(result.getUnit(), is(LengthUnit.valueOf(unit1)));
    }

    @Test
    @DisplayName("Test komplexe Berechnung")
    void testComplexCalculation() {
        // Test 1.2m + 3.4mm - 7in = ??
        Length meters = new Length(1.2, LengthUnit.METER);
        Length millimeters = new Length(3.4, LengthUnit.MILLIMETER);
        Length inches = new Length(7, LengthUnit.INCH);

        Length result = meters.add(millimeters).subtract(inches);

        // Erwartet: 1.2m + 0.0034m - 0.1778m = 1.0256m
        assertThat(result.getValue(), is(closeTo(1.0256, 0.001)));
        assertThat(result.getUnit(), is(LengthUnit.METER));

        // Test der gleichen Berechnung aber mit anderer Einheitsreihenfolge
        Length result2 = inches.subtract(meters.add(millimeters)).abs();

        // Erwartet: |0.1778m - 1.2034m| = 1.0256m (aber in Zoll)
        assertThat(result2.getValue(), is(closeTo(40.38, 0.01)));
        assertThat(result2.getUnit(), is(LengthUnit.INCH));
    }

    @ParameterizedTest
    @CsvSource({
            //   a     ,     b     ,  result
            "1.0, METER, 3.0, METER, false",
            "3.0, METER, 1.0, METER, true",
            "3.0, INCH, 1.0, METER, false"
    })
    @DisplayName("Überprüft, ob ein Länge 1 > Länge 2")
    void testIsGreaterThan(double value1, String unit1, double value2, String unit2, boolean expectedResult) {
        Length a = new Length(value1, LengthUnit.valueOf(unit1));
        Length b = new Length(value2, LengthUnit.valueOf(unit2));

        boolean result = a.isGreaterThan(b);
        assertThat(result, is(expectedResult));
    }

    @ParameterizedTest
    @CsvSource({
            //   a  , b,  result
            "37.1234, 2, 37.12",
            "45.6789, 2, 45.68",
    })
    @DisplayName("Runden des Zahlenwertes einer Länge")
    void testRound(double value1, int precision, double expectedResult) {
        Length a = new Length(value1, LengthUnit.METER);

        Length result = a.round(precision);
        assertThat(result.getValue(), is(expectedResult));
    }
}
