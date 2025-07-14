/*
 * Released under MIT License
 *
 * Copyright (c) 2025. Daniel Senften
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

package _40adt;

/**
 * Eine rationale Zahl ist eine reelle Zahl, die als Verhältnis
 * zweier ganzer Zahlen dargestellt werden kann. Um die Menge aller
 * rationalen Zahlen zu bezeichnen, wird das Formelzeichen
 * Q (Unicode U+211A: ℚ) verwendet
 * (von „Quotient“, siehe Buchstabe mit Doppelstrich). Sie umfasst alle Zahlen,
 * die sich als Bruch darstellen lassen, der sowohl im Zähler als auch im Nenner
 * ganze Zahlen enthält. Die genaue mathematische Definition beruht auf
 * Äquivalenzklassen von Paaren ganzer Zahlen.
 */
@SuppressWarnings("unused")
public class RationalNumber implements Comparable<RationalNumber> {

    //Spezialfälle für spärene Gebrauch
    public static final RationalNumber ONE = new RationalNumber(1);
    public static final RationalNumber ZERO = new RationalNumber(0, 1);

    private long numerator;   // Zähler des Bruchs
    private final long denominator; // Nenner des Bruchs

    /**
     * Instanziieren einer rationalen Zahl, wobei der Nenner des Bruchs als '1'
     * angenommen wird.
     *
     * @param value Zähler der rationalen Zahl
     */
    public RationalNumber(long value) {
        this.numerator = value;
        this.denominator = 1;
    }

    public RationalNumber(long numerator, long denominator) {

        if (denominator == 0) {
            throw new ArithmeticException("Denominator must not be 0.");
        }

        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }

        long gcd = gcd(numerator, denominator);

        this.numerator = numerator / gcd;
        this.denominator = denominator / gcd;
    }

    /**
     * Grösster gemeinsamer Teiler der beiden Zahlen
     *
     * @return grösster gemeinsamer Teiler der beiden Zahlen m und n
     */
    private static long gcd(long m, long n) {
        if (m < 0) m = -m;
        if (n < 0) n = -n;
        if (0 == n) return m;
        else return gcd(n, m % n);
    }

    /**
     * Kleinstes gemeinsames Vielfaches. Das kleinste gemeinsame Vielfache
     * zweier ganzer Zahlen m und n ist die
     * kleinste positive natürliche Zahl, die sowohl Vielfaches von
     * m als auch Vielfaches von n ist.
     *
     * @return kleinstes gemeinsames Vielfaches der beiden Zahlöen m und n
     */
    private static long lcm(long m, long n) {
        if (m < 0) m = -m;
        if (n < 0) n = -n;
        return m * (n / gcd(m, n));
    }

    /**
     * Addition zweier rationaler Zahlen
     *
     * @param other zu addierende, rationale Zahl
     * @return Resultat der Addition
     */
    public RationalNumber add(RationalNumber other) {

        // Spezialfälle
        if (this.compareTo(ZERO) == 0) return other;
        if (other.compareTo(ZERO) == 0) return this;

        // Find gcd of numerators and denominators
        long n = gcd(this.numerator, other.numerator);
        long d = gcd(this.denominator, other.denominator);

        // Kreuzproduktterme für den Zähler hinzufügen
        RationalNumber s = new RationalNumber(
                (this.numerator / n) * (other.denominator / d) + (other.numerator / n) * (this.denominator / d),
                lcm(this.denominator, other.denominator));

        // Zurück multiplizieren
        s.numerator *= n;
        return s;

    }

    public RationalNumber multiply(RationalNumber other) {
        return new RationalNumber(
                numerator * other.numerator,
                denominator * other.denominator);
    }

    /**
     * Die Signum-Funktion liefert das Vorzeichen einer rationalen Zahl.
     *
     * @return sig(x)
     */
    public int signum() {
        if (this.numerator > 0) {
            return 1;
        }
        if (this.numerator < 0) {
            return -1;
        }
        return 0;
    }

    /**
     * Berechnen des Absolutwertes |x|.
     *
     * @return Absoluter Wert der rationalen Zahl
     */
    public RationalNumber abs() {
        if (numerator >= 0) return this;
        else return negate();
    }

    /**
     * Berechnen der Negation -x.
     *
     * @return Wert für -x
     */
    public RationalNumber negate() {
        return new RationalNumber(-numerator, denominator);
    }

    /**
     * Berechnen der Differenz x-z
     *
     * @param other der abzuziehende Wert
     * @return Differenz der beiden relationalen Zahlen
     */
    public RationalNumber subtract(RationalNumber other) {
        return this.add(other.negate());
    }

    public RationalNumber oneOver() {
        return new RationalNumber(denominator, numerator);
    }

    public RationalNumber divide(RationalNumber other) {
        return this.multiply(other.oneOver());
    }

    /**
     * Potenzieren einer rationalen Zahl
     *
     * @param exponent der rationalen Zahl
     * @return Resultat der Potenzrechnung
     */
    public RationalNumber power(int exponent) {
        RationalNumber result;

        if (exponent == 0) {
            result = ONE;
        } else if (exponent < 0) {
            result = this.oneOver().power(-exponent);
        } else {
            result = new RationalNumber(
                    (long) Math.pow(numerator, exponent),
                    (long) Math.pow(denominator, exponent));
        }

        return result;
    }

    /**
     * Alias für die power-Methode
     *
     * @param exponent der rationalen Zahl
     * @return Resultat der Potenzrechnung
     */
    public RationalNumber pow(int exponent) {
        return power(exponent);
    }

    public int toInt() {
        return (int) toLong();
    }

    public long toLong() {
        return numerator / denominator;
    }

    /**
     * Liefert den Fliesskommawert der rationalen Zahl.
     *
     * @return Fliesskommawert der rationalen Zahl
     */
    public double toDouble() {
        return (double) numerator / denominator;
    }

    /**
     * Ausgabe der rationalen Zahl als String.
     *
     * @return String-Representation der rationalen Zahl
     */
    public String toString() {
        if (denominator == 1) return numerator + "";
        else return numerator + "/" + denominator;
    }


    /**
     * Vergleicht zwei rationale Zahlen
     *
     * @param b zu vergleichende rationale Zahl
     * @return { -1, 0, +1 } if a < b, a = b, or a > b
     */
    public int compareTo(RationalNumber b) {
        double left = this.numerator * b.denominator;
        double right = this.denominator * b.numerator;
        return Double.compare(left, right);
    }

    /**
     * Sind die beiden rationalen Zahlen identisch?
     *
     * @param b zu vergleichende rationale Zahl
     * @return liefert den Wert TRUE, falls die beiden rationalen Zahlen identisch sind
     */
    public boolean equals(Object b) {
        if (b == null) return false;
        if (b.getClass() != this.getClass()) return false;
        RationalNumber objToCompare = (RationalNumber) b;
        return compareTo(objToCompare) == 0;
    }
}
