package _60math;

import java.util.Deque;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;


/**
 * Performs a trigonometric operation based on the given token and value.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Reverse_Polish_notation">Wikipedia</a>
 */
public class RPNCalculator {

    private static final Pattern OPERATORS_REGEX = Pattern.compile("[-+*/]");
    protected final Deque<Double> numbers = new LinkedList<>();

    public static void main(String[] args) {
        try {
            RPNCalculator rpnCalculator;
            rpnCalculator = new RPNCalculator();
            String expression = "2 3 + sin";
            System.out.format("%s → %f%n", expression, rpnCalculator.calculate(expression));
        } catch (Exception e) {
            System.out.printf(e.getLocalizedMessage());
        }
    }

    /**
     * Performs a trigonometric operation based on the given token and value.
     *
     * @param token The trigonometric function (cos, sin).
     * @param value The value in degrees.
     * @throws IllegalArgumentException if the token is not recognized.
     */
    private void performTrigonometricOperation(String token, double value) {
        switch (token) {
            case "cos" -> numbers.push(Math.cos(Math.toRadians(value)));
            case "sin" -> numbers.push(Math.sin(Math.toRadians(value)));
            default -> throw new IllegalArgumentException("Unknown operator: " + token);
        }
    }

    /**
     * Performs an arithmetic operation based on the given token and operands.
     *
     * @param token   The arithmetic operator (+, -, *, /).
     * @param number1 The first operand.
     * @param number2 The second operand.
     */
    protected void performArithmeticOperation(String token, double number1, double number2) {
        switch (token) {
            case "+" -> numbers.push(number1 + number2);
            case "-" -> numbers.push(number1 - number2);
            case "*" -> numbers.push(number1 * number2);
            case "/" -> {
                if (number2 != 0) {
                    numbers.push(number1 / number2);
                } else {
                    throw new IllegalArgumentException("Division by zero is not allowed.");
                }
            }
            default -> throw new IllegalArgumentException("Unknown operator: " + token);
        }
    }

    /**
     * Calculates the result of a reverse Polish notation (RPN) expression.
     *
     * @param input The RPN expression as a string.
     * @return The result of the calculation.
     */
    @SuppressWarnings("java:S112")
    public double calculate(String input) {
        String[] tokens = input.split(" ");

        for (String token : tokens) {
            if (isNumeric(token)) {
                numbers.push(Double.valueOf(token));
            } else {
                try {
                    double number2 = numbers.pop();
                    if (OPERATORS_REGEX.asPredicate().test(token)) {
                        double number1 = numbers.pop();
                        performArithmeticOperation(token, number1, number2);
                    } else {
                        performTrigonometricOperation(token, number2);
                    }
                } catch (NoSuchElementException e) {
                    throw new RuntimeException("It has no values left on the stack");
                }
            }
        }

        return numbers.pop();
    }

    /**
     * Checks if a given string represents a numeric value.
     *
     * @param string The string to be checked.
     * @return true if the string represents a numeric value, false otherwise.
     */
    private boolean isNumeric(String string) {
        if (string == null) {
            return false;
        }
        try {
            Double.parseDouble(string);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }
    }
}
