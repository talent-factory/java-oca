package _60math;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.regex.Pattern;

/**
 * Performs a trigonometric operation based on the given token and value.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Reverse_Polish_notation">Wikipedia</a>
 */
public class RPNCalculator {

    private static final Pattern OPERATORS_REGEX = Pattern.compile("[-+*/]");
    private final Deque<Double> numbers = new ArrayDeque<>();

    public static void main(String[] args) {
        RPNCalculator rpnCalculator = new RPNCalculator();
        System.out.println(rpnCalculator.calculate("2 3 + sin"));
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
    private void performArithmeticOperation(String token, double number1, double number2) {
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
    public double calculate(String input) {
        String[] tokens = input.split(" ");

        for (String token : tokens) {
            if (isNumeric(token)) {
                numbers.push(Double.valueOf(token));
            } else {
                double number2 = numbers.pop();
                if (OPERATORS_REGEX.matcher(token).matches()) {
                    double number1 = numbers.pop();
                    performArithmeticOperation(token, number1, number2);

                } else {
                    performTrigonometricOperation(token, number2);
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
            Double.valueOf(string);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }
    }
}
