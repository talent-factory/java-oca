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

import lombok.Getter;

/**
 * Enum zur Darstellung verschiedener Längenmasseinheiten.
 * Jede Einheit hat einen Umrechnungsfaktor, um in Meter (die Basiseinheit) umzurechnen.
 */
@Getter
public enum LengthUnit {
    // Basiseinheit
    METER(1.0, "m"),

    // Metrische Einheiten
    KILOMETER(1000.0, "km"),
    CENTIMETER(0.01, "cm"),
    MILLIMETER(0.001, "mm"),

    // Imperiale Einheiten
    INCH(0.0254, "in"),
    FOOT(0.3048, "ft"),
    YARD(0.9144, "yd"),
    MILE(1609.344, "mi");

    private final double conversionFactor;
    private final String abbreviation;

    /**
     * Konstruktor für LengthUnit
     *
     * @param conversionFactor Faktor zur Umrechnung von dieser Einheit in Meter
     */
    LengthUnit(double conversionFactor, String abbreviation) {
        this.conversionFactor = conversionFactor;
        this.abbreviation = abbreviation;
    }

    /**
     * Rechnet einen Wert von dieser Einheit in die angegebene Einheit um
     *
     * @param value Der umzurechnende Wert
     * @param targetUnit Die Zieleinheit, in die umgerechnet werden soll
     * @return Der umgerechnete Wert
     */
    public double convert(double value, LengthUnit targetUnit) {
        // Zuerst in Meter umrechnen
        double valueInMeters = value * this.conversionFactor;

        // Dann von Meter in die Zieleinheit umrechnen
        return valueInMeters / targetUnit.conversionFactor;
    }
}
