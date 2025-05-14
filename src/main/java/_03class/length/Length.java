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

import java.math.BigDecimal;
import java.math.RoundingMode;

import lombok.Getter;

/**
 * Klasse zur Darstellung eines Längenwerts mit einer bestimmten Einheit.
 * Unterstützt arithmetische Operationen zwischen Längen in verschiedenen Einheiten.
 */
@Getter
@SuppressWarnings("ClassCanBeRecord")
public class Length {

    private final double value;
    private final LengthUnit unit;

    /**
     * Konstruktor für eine Länge mit angegebenem Wert und Einheit.
     *
     * @param value Die Grösse der Länge
     * @param unit Die Masseinheit
     */
    public Length(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    /**
     * Konvertiert diese Länge in die angegebene Einheit
     *
     * @param targetUnit Die Einheit, in die konvertiert werden soll
     * @return Ein neues Length-Objekt mit dem konvertierten Wert und der Einheit
     */
    public Length to(LengthUnit targetUnit) {
        double convertedValue = this.unit.convert(this.value, targetUnit);
        return new Length(convertedValue, targetUnit);
    }

    /**
     * Addiert eine andere Länge zu dieser
     *
     * @param other Die zu addierende Länge
     * @return Ein neues Length-Objekt mit dem Ergebnis in der Einheit dieser Länge
     */
    public Length add(Length other) {
        // Die andere Länge in diese Einheit umrechnen
        Length otherConverted = other.to(this.unit);

        // Werte addieren und die gleiche Einheit beibehalten
        return new Length(this.value + otherConverted.getValue(), this.unit);
    }

    /**
     * Subtrahiert eine andere Länge von dieser
     *
     * @param other Die zu subtrahierende Länge
     * @return Ein neues Length-Objekt mit dem Ergebnis in der Einheit dieser Länge
     */
    public Length subtract(Length other) {
        // Die andere Länge in diese Einheit umrechnen
        Length otherConverted = other.to(this.unit);

        // Werte subtrahieren und die gleiche Einheit beibehalten
        return new Length(this.value - otherConverted.getValue(), this.unit);
    }

    /**
     * Multipliziert diese Länge mit einem Skalierungsfaktor
     *
     * @param factor Der Multiplikationsfaktor
     * @return Ein neues Length-Objekt mit dem skalierten Wert
     */
    public Length multiply(double factor) {
        return new Length(this.value * factor, this.unit);
    }

    /**
     * Dividiert diese Länge durch einen Skalierungsfaktor
     *
     * @param divisor Der Wert, durch den dividiert werden soll
     * @return Ein neues Length-Objekt mit dem dividierten Wert
     * @throws IllegalArgumentException wenn der Divisor Null ist
     */
    public Length divide(double divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Division durch Null ist nicht möglich");
        }
        return new Length(this.value / divisor, this.unit);
    }

    /**
     * Vergleicht diese Länge mit einer anderen Länge
     *
     * @param obj Das zu vergleichende Objekt
     * @return true, wenn die Längen gleich sind, sonst false
     */
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Length other = (Length) obj;

        // Beide für den Vergleich in Meter umrechnen
        double thisInMeters = this.unit.convert(this.value, LengthUnit.METER);
        double otherInMeters = other.unit.convert(other.value, LengthUnit.METER);

        // Mit einer kleinen Toleranz für Fließkomma-Vergleiche vergleichen
        return Math.abs(thisInMeters - otherInMeters) < 1e-10;
    }

    /**
     * Generiert einen Hash-Code für diese Länge
     *
     * @return Der Hash-Code
     */
    @Override
    public int hashCode() {
        // In Meter umrechnen für einen konsistenten Hash-Code
        double valueInMeters = this.unit.convert(this.value, LengthUnit.METER);
        return Double.hashCode(valueInMeters);
    }

    /**
     * Gibt eine String-Darstellung dieser Länge zurück
     *
     * @return Ein String im Format "Wert Einheit"
     */
    @Override
    public String toString() {
        return value + " " + unit.getAbbreviation();
    }

    /**
     * Vergleicht diese Länge mit einer anderen und gibt die grössere zurück
     *
     * @param other Die zu vergleichende Länge
     * @return Die größere Länge
     */
    public Length max(Length other) {
        // Beide für den Vergleich in Meter umrechnen
        double thisInMeters = this.unit.convert(this.value, LengthUnit.METER);
        double otherInMeters = other.unit.convert(other.value, LengthUnit.METER);

        if (thisInMeters >= otherInMeters) {
            return this;
        } else {
            return other;
        }
    }

    /**
     * Vergleicht diese Länge mit einer anderen und gibt die kleinere zurück
     *
     * @param other Die zu vergleichende Länge
     * @return Die kleinere Länge
     */
    public Length min(Length other) {
        // Beide für den Vergleich in Meter umrechnen
        double thisInMeters = this.unit.convert(this.value, LengthUnit.METER);
        double otherInMeters = other.unit.convert(other.value, LengthUnit.METER);

        if (thisInMeters <= otherInMeters) {
            return this;
        } else {
            return other;
        }
    }

    /**
     * Erstellt einen Absolutwert dieser Länge
     *
     * @return Eine neue Länge mit dem Absolutwert
     */
    public Length abs() {
        return new Length(Math.abs(this.value), this.unit);
    }

    /**
     * Prüft, ob diese Länge grösser als die andere Länge ist.
     *
     * @param b Die zu vergleichende Länge
     * @return true, wenn diese Länge größer ist, sonst false
     */
    public boolean isGreaterThan(Length b) {
        Length otherConverted = b.to(this.unit); // this -> a
        return this.value > otherConverted.getValue();
    }

    /**
     * Prüft, ob diese Länge kleiner oder gleich der anderen Länge ist.
     *
     * @param other Die zu vergleichende Länge
     * @return true, wenn diese Länge kleiner oder gleich ist, sonst false
     */
    public boolean isLessThanOrEqual(Length other) {
        // Die andere Länge in diese Einheit umrechnen
        Length otherConverted = other.to(this.unit);
        
        // Prüfen, ob dieser Wert kleiner oder gleich dem anderen Wert ist
        return this.value <= otherConverted.getValue();
    }

    /**
     * Erstellt eine neue Länge in Metern
     *
     * @param value Der Wert in Metern
     * @return Ein neues Length-Objekt mit der angegebenen Länge in Metern
     */
    public static Length ofMeters(double value) {
        return new Length(value, LengthUnit.METER);
    }

    /**
     * Rundet den Wert auf eine bestimmte Anzahl von Dezimalstellen
     *
     * Beispiel:
     * <pre>
     *     Length length = new Length(37.12345, LengthUnit.METER);
     *     Length rounded = length.round(2); // rounded = 37.12
     * </pre>
     * @param decimalPlaces Anzahl der Dezimalstellen
     * @return Eine neue Length mit gerundetem Wert
     */
    public Length round(int decimalPlaces) {
        BigDecimal roundedValue = BigDecimal.valueOf(this.value);
        roundedValue = roundedValue.setScale(decimalPlaces, RoundingMode.HALF_EVEN);
        return new Length(roundedValue.doubleValue(), this.unit);
    }

    /**
     * Rundet den Wert auf die nächste ganze Zahl ab
     *
     * @return Eine neue Length mit abgerundetem Wert
     */
    public Length floor() {
        // Math.floor rundet auf die nächste ganze Zahl ab
        double flooredValue = Math.floor(this.value);
        return new Length(flooredValue, this.unit);
    }

    /**
     * Rundet den Wert auf die nächste ganze Zahl auf
     *
     * @return Eine neue Length mit aufgerundetem Wert
     */
    public Length ceil() {
        // Math.ceil rundet auf die nächste ganze Zahl auf
        double ceiledValue = Math.ceil(this.value);
        return new Length(ceiledValue, this.unit);
    }

    /**
     * Erstellt ein Length-Objekt aus einem String
     *
     * @param lengthString String im Format "Wert Einheit", z.B. "12.5 m" oder "3 ft"
     * @return Das entsprechende Length-Objekt
     * @throws IllegalArgumentException wenn der String nicht korrekt formatiert ist
     */
    public static Length parse(String lengthString) {
        if (lengthString == null || lengthString.trim().isEmpty()) {
            throw new IllegalArgumentException("Der Längenstring darf nicht null oder leer sein");
        }
        
        // String in Wert und Einheit aufteilen
        String[] parts = lengthString.trim().split("\\s+", 2);
        
        if (parts.length != 2) {
            throw new IllegalArgumentException("Ungültiges Format. Erwartet: 'Wert Einheit', z.B. '12.5 m'");
        }
        
        try {
            // Wert parsen
            double value = Double.parseDouble(parts[0]);
            
            // Einheit parsen
            String unitStr = parts[1].toLowerCase();
            LengthUnit unit = null;
            
            // Einheit anhand der Abkürzung finden
            for (LengthUnit u : LengthUnit.values()) {
                if (u.getAbbreviation().equalsIgnoreCase(unitStr)) {
                    unit = u;
                    break;
                }
            }
            
            if (unit == null) {
                throw new IllegalArgumentException("Unbekannte Einheit: " + unitStr);
            }
            
            return new Length(value, unit);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ungültiger Zahlenwert: " + parts[0], e);
        }
    }

}
