/*
 * Released under MIT License
 *
 * Copyright (©) 2023 Daniel Senften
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

package _60math;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SuppressWarnings("all")
class RationalNumberTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("1/10, -1/10, 1/-10, -1/-10")
    void defineSomeRationalNumbers() {
        assertThat(new RationalNumber(1, 10).toString()).hasToString("1/10");
        assertThat(new RationalNumber(-1, 10).toString()).hasToString("-1/10");
        assertThat(new RationalNumber(1, -10).toString()).hasToString("-1/10");
        assertThat(new RationalNumber(-1, -10).toString()).hasToString("1/10");
    }

    @Test
    @DisplayName("2/6 → 1/3")
    void testReduceRationalNumber() {
        assertThat(new RationalNumber(2, 6).toString()).hasToString("1/3");
    }

    @Test
    @DisplayName("1/0 → Exception")
    void testException() {
        assertThatThrownBy(() -> new RationalNumber(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Denominator must not be 0.");
    }

    @Test
    @DisplayName("ZERO, ONE")
    void testConstantValues() {
        assertThat(RationalNumber.ZERO.toString()).hasToString("0");
        assertThat(RationalNumber.ONE.toString()).hasToString("1");
    }

    @Test
    @DisplayName("1/2 + 1/2 → 1; 1/3 + 1/3 → 2/3")
    void addRationalNumbers() {
        // Test: 1/2 + 1/2 = 1
        RationalNumber oneHalf = new RationalNumber(1, 2);
        RationalNumber sum1 = oneHalf.add(oneHalf);
        assertThat(sum1).isEqualTo(RationalNumber.ONE);
        
        // Test: 1/3 + 1/3 = 2/3
        RationalNumber oneThird = new RationalNumber(1, 3);
        RationalNumber sum2 = oneThird.add(oneThird);
        assertThat(sum2).isEqualTo(new RationalNumber(2, 3));
    }

    @Test
    @DisplayName("3/5 x 1/4 → 3/20")
    void multiplyRationalNumbers() {
        // Test: 3/5 * 1/4 = 3/20
        RationalNumber threeOverFive = new RationalNumber(3, 5);
        RationalNumber oneQuarter = new RationalNumber(1, 4);
        RationalNumber product = threeOverFive.multiply(oneQuarter);
        
        assertThat(product).isEqualTo(new RationalNumber(3, 20));
    }

    @Test
    @DisplayName("(1/2) ^ 2 → 1/4)")
    void powRationalNumbers() {
        // Test: (1/2)^2 = 1/4
        RationalNumber oneHalf = new RationalNumber(1, 2);
        RationalNumber result = oneHalf.pow(2);
        
        assertThat(result).isEqualTo(new RationalNumber(1, 4));
        
        // Zusätzlicher Test: (2/3)^3 = 8/27
        RationalNumber twoThirds = new RationalNumber(2, 3);
        RationalNumber cubedResult = twoThirds.pow(3);
        
        assertThat(cubedResult).isEqualTo(new RationalNumber(8, 27));
    }
}
