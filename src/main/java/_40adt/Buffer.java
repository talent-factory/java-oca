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

package _40adt;

import java.util.Collection;
import java.util.Iterator;

/**
 * Generelle Beschreibung eines Datenspeichers.
 */
public interface Buffer<T extends Comparable<T>> extends Iterable<T> {

    /**
     * Hinzufügen eins neuen Elementes in der Datenstruktur. Elemente mit dem
     * Wert {@code null} werden nicht akzeptiert.
     *
     * @param element hinzuzufügendes Element
     */
    void add(T element);

    /**
     * Entfernen eines Elements aus der Datenstruktur
     *
     * @return Element aus der Datenstruktur
     */
    T remove();

    /**
     * Hat es Elemente in der Datenstruktur
     *
     * @return {@code true}, falls die Datenstruktur leer ist
     */
    default boolean isEmpty() {
        Iterator<T> iterator = this.iterator();
        return !iterator.hasNext();
    }

    /**
     * Aktuelle Anzahl Elemente in der Datenstruktur.
     *
     * @return aktuelle Grösse der Datenstruktur.
     */
    int size();

    /**
     * Überprüft, ab der gesuchte Wert in der Datenstruktur vorhanden ist.
     *
     * @param element gesuchter Wert
     * @return {@code true}, falls der gesuchte Wert vorhanden ist
     */
    default boolean contains(T element) {
        for (T current : this) {
            if (current.equals(element))
                return true;
        }
        return false;
    }

    /**
     * Fügt alle Elemente der Sammlung {@code collection} sequentiell in
     * dieser Datenstruktur ein.
     *
     * @param collection Liste der einzufügenden Elemente
     */
    default void addAll(Collection<? extends T> collection) {
        collection.forEach(this::add);
    }
}
