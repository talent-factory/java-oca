/*
 * Released under MIT License
 *
 * Copyright (©) 2022 Daniel Senften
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

package _26class;

import lombok.Data;
import lombok.NonNull;

/**
 * Mit dieser Klasse wollen wir ein beliebiges Längenmass
 * (s. <a href="https://de.wikipedia.org/wiki/L%C3%A4ngenma%C3%9F">Wikipedia</a> abbilden.
 */
@Data
public class Length implements Comparable<Length> {

    /**
     * Interne Repräsentation der Länge.
     */
    private final double value;

    /**
     * Einheit des Längenobjektes.
     */
    private final LengthUnit unit;

    /**
     * Erstellen eines neuen Längenmasses. Mit diesem Null-Argument-Konstruktor
     * wird ein neues Objekt der Länge `0 Meter` instanziiert.
     */
    public Length() {
        this(0, LengthUnit.METER);
    }


    /**
     * Erstellen eines neuen Längenmasses mit den gewünschten Parametern. Ein
     * Längenmass kann sowohl negative, als auch positive Werte beinhalten. Als
     * Einheit wird in diesem Fall `Meter` angenommen;
     *
     * @param value Längenmass im der gewünschten Einheit
     */
    public Length(double value) {
        this(value, LengthUnit.METER);
    }


    /**
     * Erstellen eines neuen Längenmasses mit den gewünschten Parametern. Ein
     * Längenmass kann sowohl negative, als auch positive Werte beinhalten.
     *
     * @param value Längenmass in der gewünschten Einheit
     * @param unit  Einheit unseres Längenmasses
     */
    public Length(double value, @NonNull LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }


    /**
     * Zusammenzählen zweier Längenobjekte, wobei die Einheit des Resultates immer
     * der Einheit des linken Summanden entsprocht.
     *
     * @param other zu addierendes Objekt
     * @return Resultat der Addition
     */
    public Length add(Length other) {
        if (value != other.getValue())
            return new Length(
                    value * unit.getFactor() +
                            other.value * other.unit.getFactor(),
                    LengthUnit.METER).convertTo(unit);

        return new Length(value + other.value, unit);
    }


    /**
     * Konvertieren einer Länge in die gewünschte Einheit.
     *
     * @param other Zieleinheit des Längenmasses
     * @return konvertiertes Länge
     */
    public Length convertTo(LengthUnit other) {
        return (other == LengthUnit.METER)
                ? new Length(value * unit.getFactor(), other)
                : new Length(value * (1 / other.getFactor()), other);
    }


    /**
     * Vergleicht dieses Objekt mit dem angegebenen Objekt. Gibt eine
     * negative Zahl, 0 oder eine positive Zahl zurück, je nachdem, ob
     * das Objekt kleiner als, gleich oder grösser als das angegebene Objekt ist.
     *
     * @param other das zu vergleichende Objekt
     * @return eine negative Zahl, 0 oder eine positive Zahl zurück, je nachdem,
     * ob das Objekt kleiner als, gleich oder grösser als das angegebene Objekt ist.
     */
    @Override
    public int compareTo(Length other) {
        return Double.compare(value, convertTo(unit).value);
    }
}
