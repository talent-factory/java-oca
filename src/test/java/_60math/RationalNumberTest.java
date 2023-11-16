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
        assertThat(new RationalNumber(1, 2).add(new RationalNumber(1, 2)).toString()).hasToString("1");
        assertThat(new RationalNumber(1, 3).add(new RationalNumber(1, 3)).toString()).hasToString("2/3");
    }

    @Test
    @DisplayName("3/5 x 1/4 → 3/20")
    void multiplyRationalNumbers() {
        assertThat(new RationalNumber(3, 5).multiply(new RationalNumber(1, 4)).toString()).hasToString("3/20");
    }

    @Test
    @DisplayName("valueOf().. 1/2, 0.5, 3")
    void testValueOf() {
        assertThat(RationalNumber.valueOf("1/2").toString()).hasToString("1/2");
        assertThat(RationalNumber.valueOf("0.5").toString()).hasToString("1/2");
        assertThat(RationalNumber.valueOf("3").toString()).hasToString("3");
    }

    @Test
    @DisplayName("sum(list)")
    void sumOfValues() {
        RationalNumber[] list = {
                new RationalNumber(1, 2),
                new RationalNumber(1, 3),
                new RationalNumber(1, 6),
        };
        assertThat(RationalNumber.sum(list)).isEqualTo(RationalNumber.valueOf("1"));
    }

    @Test
    @DisplayName("sum(null)")
    void sumOfValuesWithNullList() {
        assertThatThrownBy(() -> RationalNumber.sum(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("list is marked non-null but is null");
    }

    @Test
    @DisplayName("avg(null)")
    void avgOfValuesWithNullList() {
        assertThatThrownBy(() -> RationalNumber.avg(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("list is marked non-null but is null");
    }

    @Test
    @DisplayName("avg(list)")
    void testAvg() {
        RationalNumber[] list1 = {
                new RationalNumber(1, 2),
                new RationalNumber(3, 4)
        };
        assertThat(RationalNumber.avg(list1)).isEqualTo(RationalNumber.valueOf("5/8"));

        RationalNumber[] list2 = {
                new RationalNumber(1, 3),
                new RationalNumber(2, 3),
                new RationalNumber(4, 3)
        };
        assertThat(RationalNumber.avg(list2)).isEqualTo(RationalNumber.valueOf("7/9"));

        RationalNumber[] list3 = {};
        assertThat(RationalNumber.avg(list3)).isNull();
    }

    @Test
    @DisplayName("sum(list) with empty list")
    void sum_withEmptyList_returnsNull() {
        RationalNumber[] numbers = {};
        RationalNumber sum = RationalNumber.sum(numbers);
        assertThat(sum).isNull();
    }

    @Test
    @DisplayName("sum(list) with single element list")
    void sum_withSingleElementList_returnsElement() {
        RationalNumber[] numbers = {
                new RationalNumber(1, 2)
        };
        RationalNumber sum = RationalNumber.sum(numbers);
        assertThat(sum).isEqualTo(new RationalNumber(1, 2));
    }

    @Test
    @DisplayName("sum(list) with multiple element list")
    void sum_withMultipleElementList_returnsSum() {
        RationalNumber[] numbers = {
                new RationalNumber(1, 2),
                new RationalNumber(3, 4),
                new RationalNumber(5, 6)
        };
        RationalNumber sum = RationalNumber.sum(numbers);
        assertThat(sum).isEqualTo(new RationalNumber(25, 12));
    }
}
