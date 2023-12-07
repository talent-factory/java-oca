package _60math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RPNCalculatorTest {

    // performs addition operation correctly with positive numbers
    @Test
    void test_addition_operation_with_positive_numbers() {
        RPNCalculator rpnCalculator = new RPNCalculator();
        rpnCalculator.performArithmeticOperation("+", 2.0, 3.0);
        assertEquals(5.0, rpnCalculator.numbers.pop(), 0.0001);
    }

    // performs subtraction operation correctly with positive numbers
    @Test
    void test_subtraction_operation_with_positive_numbers() {
        RPNCalculator rpnCalculator = new RPNCalculator();
        rpnCalculator.performArithmeticOperation("-", 5.0, 3.0);
        assertEquals(2.0, rpnCalculator.numbers.pop(), 0.0001);
    }

    // performs multiplication operation correctly with positive numbers
    @Test
    void test_multiplication_operation_with_positive_numbers() {
        RPNCalculator rpnCalculator = new RPNCalculator();
        rpnCalculator.performArithmeticOperation("*", 2.0, 3.0);
        assertEquals(6.0, rpnCalculator.numbers.pop(), 0.0001);
    }

    // throws IllegalArgumentException when the operator is not recognized
    @Test
    void test_illegal_argument_exception_when_operator_not_recognized() {
        RPNCalculator rpnCalculator = new RPNCalculator();
        assertThrows(IllegalArgumentException.class,
                () -> rpnCalculator.performArithmeticOperation("?", 2.0, 3.0));
    }

    // throws IllegalArgumentException when dividing by zero
    @Test
    void test_illegal_argument_exception_when_dividing_by_zero() {
        RPNCalculator rpnCalculator = new RPNCalculator();
        assertThrows(IllegalArgumentException.class,
                () -> rpnCalculator.performArithmeticOperation("/", 2.0, 0.0));
    }

    // performs division operation correctly with positive numbers
    @Test
    void test_division_operation_with_positive_numbers() {
        RPNCalculator rpnCalculator = new RPNCalculator();
        rpnCalculator.performArithmeticOperation("/", 6.0, 2.0);
        assertEquals(3.0, rpnCalculator.numbers.pop(), 0.0001);
    }


}
