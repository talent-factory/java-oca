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

/**
 * Demonstration der Length-Klasse Funktionalität.
 */
public class LengthDemo {

    public static void main(String[] args) {
        // Erstellen einiger Längen in verschiedenen Einheiten
        Length meter = Length.ofMeters(1.2);
        Length millimeter = new Length(3.4, LengthUnit.MILLIMETER);
        Length inch = new Length(7, LengthUnit.INCH);

        System.out.println("Ursprüngliche Längen:");
        System.out.println("Meter: " + meter);
        System.out.println("Millimeter: " + millimeter);
        System.out.println("Zoll: " + inch);

        // Umrechnung zwischen Einheiten
        System.out.println("\nUmrechnungen:");
        System.out.println("1.2 Meter in Zentimeter: " + meter.to(LengthUnit.CENTIMETER));
        System.out.println("7 Zoll in Millimeter: " + inch.to(LengthUnit.MILLIMETER));

        // Durchführen einiger arithmetischer Operationen
        System.out.println("\nArithmetische Operationen:");
        Length sum = meter.add(millimeter);
        System.out.println("1.2m + 3.4mm = " + sum);

        Length difference = meter.subtract(inch);
        System.out.println("1.2m - 7in = " + difference);

        Length scaled = meter.multiply(2.5);
        System.out.println("1.2m * 2.5 = " + scaled);

        // Komplexe Berechnung: 1.2m + 3.4mm - 7in
        Length complexResult = meter.add(millimeter).subtract(inch);
        System.out.println("\nKomplexe Berechnung:");
        System.out.println("1.2m + 3.4mm - 7in = " + complexResult);
        System.out.println("Ergebnis in verschiedenen Einheiten:");
        System.out.println("In Zentimeter: " + complexResult.to(LengthUnit.CENTIMETER));
        System.out.println("In Zoll: " + complexResult.to(LengthUnit.INCH));

        // Längen vergleichen
        System.out.println("\nVergleiche:");
        Length length1 = new Length(1, LengthUnit.METER);
        Length length2 = new Length(100, LengthUnit.CENTIMETER);
        System.out.println("Ist 1m gleich 100cm? " + length1.equals(length2));

        Length length3 = new Length(39.37, LengthUnit.INCH);
        System.out.println("Ist 1m gleich 39.37in? " + length1.equals(length3));

        // Maximum/Minimum finden
        Length length4 = new Length(1.5, LengthUnit.METER);
        System.out.println("\nMaximum und Minimum:");
        System.out.println("Maximum von 1m und 1.5m: " + length1.max(length4));
        System.out.println("Minimum von 1m und 1.5m: " + length1.min(length4));
    }
}
