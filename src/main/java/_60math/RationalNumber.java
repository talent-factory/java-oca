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

import lombok.NonNull;

import java.util.Objects;
import java.util.Scanner;

/**
 * Eine rationale Zahl ist eine reelle Zahl, die als Verhältnis zweier ganzer
 * Zahlen dargestellt werden kann. Um die Menge aller rationalen Zahlen zu
 * bezeichnen, wird das Formelzeichen Q (Unicode U+211A: ℚ) verwendet
 * (von „Quotient“, siehe Buchstabe mit Doppelstrich). Sie umfasst alle Zahlen,
 * die sich als Bruch darstellen lassen, der sowohl im Zähler als auch im Nenner
 * ganze Zahlen enthält. Die genaue mathematische Definition beruht auf
 * Äquivalenzklassen von Paaren ganzer Zahlen.
 *
 * @see <a href="https://de.wikipedia.org/wiki/Rationale_Zahl">Wikipedia</a>
 */
@SuppressWarnings("all")
public class RationalNumber extends Number implements Comparable<RationalNumber> {

    // Einige vordefinierte Konstanten
    public static final RationalNumber ZERO = new RationalNumber(0);
    public static final RationalNumber ONE = new RationalNumber(1);

    public static final String SIGN = "[-+]?";
    public static final String OPERATOR = "[-+*/]";
    public static final String RATIONAL_NUMBER = SIGN + "\\d+(/\\d+)?";
    public static final String EVALUATION_INPUT = "^" + RATIONAL_NUMBER + "(" + OPERATOR + RATIONAL_NUMBER + ")*$";

    /**
     * Zähler der rationalen Zahl
     */
    private long numerator;

    /**
     * Nenner der rationalen Zahl
     */
    private long denominator;

    /**
     * Erstellt eine rationale Zahl aus den beiden Werten {@code numerator} und
     * {@code denominator}.
     *
     * @param numerator   Zähler der rationalen Zahl
     * @param denominator Nenner der rationalen Zahl
     */
    public RationalNumber(long numerator, long denominator) {

        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator must not be 0.");
        }

        if (denominator < 0) {
            numerator *= -1;
            denominator *= -1;
        }

        this.numerator = numerator;
        this.denominator = denominator;

        reduce();
    }

    /**
     * Erstellen einer rationalen Zahl, wobei der Nenner des Bruchs als {@code 1}
     * angenommen wird.
     *
     * @param value Zähler der rationalen Zahl
     */
    public RationalNumber(long value) {
        this(value, 1);
    }

    /**
     * Berechnet den grössten gemeinsamen Teiler der beiden Zahlen {@code m}
     * und {@code n}.
     *
     * @return grösster gemeinsamer Teiler der beiden Zahlen
     */
    private static long gcd(long m, long n) {
        m = Math.abs(m);
        n = Math.abs(n);
        return (n == 0) ? m : gcd(n, m % n);
    }

    /**
     * Berechnet das kleinste gemeinsame Vielfache. Das kleinste gemeinsame
     * Vielfache zweier ganzer Zahlen {@code m} und {@code n} ist die
     * kleinste positive natürliche Zahl, die sowohl Vielfaches von {@code m}
     * als auch Vielfaches von {@code n} ist.
     *
     * @return kleinstes gemeinsames Vielfaches der beiden Zahlen
     */
    private static long lcm(long m, long n) {
        m = Math.abs(m);
        n = Math.abs(n);
        return m * (n / gcd(m, n));
    }

    /**
     * Diese Funktion berechnet den Ausdruck.
     *
     * @param expression zu berechnender Ausdruck
     * @return Resultat der Berechnung
     */
    public static RationalNumber evaluate(String expression) {

        // Entfernen von Leerzeichen und trimmen der Eingabe
        expression = expression.replaceAll("\\s", "").trim();

        // Überprüfen, ob der Ausdruck eine valide Berechnung ist
        if (!expression.matches(EVALUATION_INPUT)) {
            System.out.println("Ungültiger Ausdruck. Bitte erneut eingeben.");
            return null;
        }

        // Erstellen eines Scanners für die Eingabe
        try (Scanner scanner = new Scanner(expression)) {

            // Initialisieren des ersten Bruchs mit dem ersten eingegebenen Wert
            RationalNumber result = getRationalNumber(scanner);

            // Schleife durch die restlichen Teile der Eingabe
            while (scanner.hasNext()) {
                // Extrahieren des Operators und des nächsten Bruchs
                String operator = getOperator(scanner);
                RationalNumber operand = getRationalNumber(scanner);

                // Durchführen der entsprechenden Operation
                result = switch (operator) {
                    case "+" -> result.add(operand);
                    case "-" -> result.subtract(operand);
                    case "*" -> result.multiply(operand);
                    case "/" -> result.divide(operand);
                    default -> throw new IllegalArgumentException("Ungültiger Operator: " + operator);
                };
            }

            return result;
        }
    }

    /**
     * Diese Funktion liest den nächsten Bruch aus dem Scanner und konvertiert ihn in ein RationalNumber-Objekt.
     *
     * @param scanner der Scanner, aus dem der Bruch gelesen werden soll
     * @return der gelesene Bruch als RationalNumber-Objekt
     */
    private static RationalNumber getRationalNumber(Scanner scanner) {
        RationalNumber result;
        String next = scanner.findInLine(RATIONAL_NUMBER);
        result = RationalNumber.valueOf(next);
        return result;
    }

    /**
     * Diese Funktion liest den Operator aus dem gegebenen Scanner ein.
     *
     * @param scanner der Scanner, aus dem der Operator eingelesen wird
     * @return der eingelesene Operator
     */
    private static String getOperator(Scanner scanner) {
        return scanner.findInLine(OPERATOR);
    }

    /**
     * Erzeugt eine rationale Zahl aus dem übergebenen Stringwert (z.B. "1/2" oder "0.5")
     *
     * @param valueStr der Stringwert, aus dem die rationale Zahl erzeugt werden soll
     * @return die erzeugte rationale Zahl
     */
    public static RationalNumber valueOf(String valueStr) {
        valueStr = valueStr.trim();

        if (valueStr.contains("/")) {
            String[] values = valueStr.split("/");
            long numerator = Long.parseLong(values[0]);
            long denominator = Long.parseLong(values[1]);

            return new RationalNumber(numerator, denominator);
        } else {
            return RationalNumber.valueOf(Double.parseDouble(valueStr));
        }

    }

    /**
     * Erzeugt eine rationale Zahl aus dem übergebenen Double-Wert.
     *
     * @param value der Double-Wert, aus dem die rationale Zahl erzeugt werden soll
     * @return die erzeugte rationale Zahl
     */
    public static RationalNumber valueOf(double value) {
        String valueStr = Double.toString(value);
        int numOfDigits = valueStr.length() - valueStr.indexOf('.') - 1;

        long numerator = (long) (value * Math.pow(10, numOfDigits));
        long denominator = (long) Math.pow(10, numOfDigits);

        return new RationalNumber(numerator, denominator);
    }

    /**
     * Berechnet die Summe der übergebenen rationalen Zahlen.
     *
     * @param list ein Array von RationalNumber-Objekten, aus denen die Summe berechnet werden soll
     * @return die Summe der rationalen Zahlen als RationalNumber-Objekt
     */
    public static RationalNumber sum(RationalNumber[] list) {
        if (list.length > 0) {
            RationalNumber sum = list[0];
            for (int i = 1; i < list.length; i++) {
                sum = sum.add(list[i]);
            }
            return sum;
        }
        return null;
    }

    /**
     * Reduziert (Kürzt) diese rationale Zahl, indem sowohl der Zähler als auch der
     * Nenner durch ihren grössten gemeinsamen Teiler dividiert werden.
     */
    private void reduce() {
        if (numerator != 0) {
            long common = gcd(Math.abs(numerator), denominator);
            numerator = numerator / common;
            denominator = denominator / common;
        }
    }

    /**
     * Addition zweier rationaler Zahlen.
     *
     * @param other zu addierende, rationale Zahl
     * @return Resultat der Addition
     */
    public RationalNumber add(RationalNumber other) {

        // Spezialfälle
        if (this.compareTo(ZERO) == 0) return other;
        if (other.compareTo(ZERO) == 0) return this;

        return new RationalNumber(
                numerator * other.denominator + other.numerator * denominator,
                denominator * other.denominator);
    }

    /**
     * Berechnen der Differenz zweier rationaler Zahlen.
     *
     * @param other der abzuziehende Wert
     * @return Differenz der beiden relationalen Zahlen
     */
    public RationalNumber subtract(RationalNumber other) {
        return this.add(other.negate());
    }

    /**
     * Multipliziert diese rationale Zahl mit der als Parameter übergebenen Zahl.
     *
     * @param other zu multiplizierende, rationale Zahl
     * @return Resultat der Multiplikation
     */
    public RationalNumber multiply(RationalNumber other) {
        return new RationalNumber(
                numerator * other.numerator,
                denominator * other.denominator);
    }

    /**
     * Potenzieren einer rationalen Zahl.
     *
     * @param exponent der rationalen Zahl
     * @return Resultat der Potenzrechnung
     */
    public RationalNumber pow(int exponent) {
        RationalNumber result;

        if (exponent == 0) {
            result = ONE;
        } else if (exponent < 0) {
            result = this.reciprocal().pow(-exponent);
        } else {
            result = new RationalNumber(
                    (long) Math.pow(numerator, exponent),
                    (long) Math.pow(denominator, exponent));
        }

        return result;
    }

    /**
     * Dividiert diese rationale Zahl durch die als Parameter übergebene Zahl
     * durch Multiplikation mit dem Kehrwert der zweiten rationalen Zahl.
     *
     * @param other zu dividierende, rationale Zahl
     * @return Resultat der Division
     */
    public RationalNumber divide(RationalNumber other) {
        return multiply(other.reciprocal());
    }

    /**
     * Berechnet den Durchschnitt eines Arrays von RationalNumber-Objekten.
     *
     * @param list das Array von RationalNumber-Objekten zur Berechnung des Durchschnitts
     * @return der Durchschnitt der RationalNumber-Objekte im Array, oder null, wenn das Array leer ist
     */
    public static RationalNumber avg(@NonNull RationalNumber[] list) {
        if (list.length > 0) {
            RationalNumber sum = ZERO;
            for (int i = 0; i < list.length; i++) {
                sum = sum.add(list[i]);
            }
            return sum.divide(new RationalNumber(list.length));
        }
        return null;
    }

    /**
     * Berechnen des Absolutwertes {@code |x|}.
     *
     * @return Absoluter Wert der rationalen Zahl
     */
    public RationalNumber abs() {
        if (numerator >= 0) return this;
        else return negate();
    }

    /**
     * Berechnen der Negation {@code -x}.
     *
     * @return Wert für {@code -x}
     */
    public RationalNumber negate() {
        return new RationalNumber(-numerator, denominator);
    }

    /**
     * Gibt den Kehrwert dieser rationalen Zahl zurück.
     *
     * @return Kehrwert der rationalen Zahl
     */
    public RationalNumber reciprocal() {
        return new RationalNumber(denominator, numerator);
    }

    /**
     * Ausgabe der rationalen Zahl als Zeichenkette.
     *
     * @return Darstellung (als {@link String}) der rationalen Zahl
     */
    public String toString() {
        if (numerator == 0) return "0";
        if (denominator == 1) return "" + numerator;
        return numerator + "/" + denominator;
    }

    /**
     * Sind die beiden rationalen Zahlen identisch?
     *
     * @param other zu vergleichende rationale Zahl
     * @return liefert den Wert {@code true}, falls die beiden rationalen Zahlen
     * identisch sind
     */
    @Override
    public boolean equals(Object other) {
        if (other == null) return false;
        if (other.getClass() != this.getClass()) return false;
        RationalNumber objToCompare = (RationalNumber) other;
        return compareTo(objToCompare) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }

    /**
     * Vergleicht zwei rationale Zahlen.
     *
     * @param other zu vergleichende rationale Zahl
     * @return { -1, 0, +1 } wenn a &lt; b, a = b, oder a &gt; b
     */
    @Override
    public int compareTo(RationalNumber other) {
        double left = (double) this.numerator * other.denominator;
        double right = (double) this.denominator * other.numerator;
        return Double.compare(left, right);
    }

    /**
     * Gibt den Wert der rationalen Zahl als {@code int} zurück.
     *
     * @return rationale Zahl als {@code int}
     */
    @Override
    public int intValue() {
        return (int) longValue();
    }

    /**
     * Gibt den Wert der rationalen Zahl als {@code long} zurück.
     *
     * @return rationale Zahl als {@code long}
     */
    @Override
    public long longValue() {
        return numerator / denominator;
    }

    /**
     * Gibt den Wert der rationalen Zahl als {@code float} zurück.
     *
     * @return rationale Zahl als {@code float}
     */
    @Override
    public float floatValue() {
        return (float) doubleValue();
    }

    /**
     * Gibt den Wert der rationalen Zahl als {@code double} zurück.
     *
     * @return rationale Zahl als {@code double}
     */
    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }
}
