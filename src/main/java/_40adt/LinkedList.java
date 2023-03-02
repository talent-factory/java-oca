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

import lombok.NonNull;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

@SuppressWarnings("unchecked")
public class LinkedList<T extends Comparable<T>> implements Buffer<T> {

    private Node<T> root;
    private int size;

    /**
     * Hinzufügen eins neuen Elementes in der Datenstruktur. Elemente mit dem
     * Wert {@code null} werden nicht akzeptiert.
     *
     * @param element hinzuzufügendes Element
     */
    @Override
    public void add(T element) {
        Objects.requireNonNull(element, "Null values are not allowed.");

        if (isEmpty()) {
            root = new Node<>(element);
            size++;
        }

        int cmp;
        Node<T> parent;
        Node<T> current = root;

        do {
            cmp = current.object.compareTo(element);
            if (cmp == 0) return; // ignore identical objects
            parent = current;
            current = (cmp > 0) ? null : current.next;
        } while (current != null);

        Node<T> node = new Node<>(element);
        if (cmp > 0) {
            node.prev = parent.prev;
            parent.prev = node;
            node.next = parent;
            if (node.prev == null)
                root = node;
            else
                node.prev.next = node;
        } else {
            node.next = parent.next;
            node.prev = parent;
            parent.next = node;
        }

        size++;
    }

    /**
     * Entfernen des ersten Elementes aus der Datenstruktur
     *
     * @return das soeben gelöschte Element aus der Datenstruktur
     */
    public T remove() {
        T element = null;
        if (root != null) {
            element = root.object;
            root = root.next;
        }
        return element;
    }

    /**
     * Aktuelle Anzahl Elemente in der Datenstruktur.
     *
     * @return aktuelle Grösse der Datenstruktur.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Wir ausschliesslich für interne Tests verwendet
     */
    private ArrayList<T> toList() {

        ArrayList<T> list = new ArrayList<>();

        Node<T> current = root;    // Initialisierung der Schleife
        while (current != null) {  // Abbruchkriterium
            list.add(current.object);
            current = current.next;
        }

        return list;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other)
            return true;

        if (!(other instanceof LinkedList))
            return false;

        if (size != ((LinkedList<T>) other).size())
            return false;

        return toList().equals(((LinkedList<T>) other).toList());
    }

    @Override
    public int hashCode() {
        return toList().hashCode();
    }

    /**
     * Returns an iterator over elements of type {@code T}.
     *
     * @return an Iterator.
     */
    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator();
    }

    /**
     * Repräsentiert einen einzelnen Knoten in unserer Datensturktur
     *
     * @param <T> konkreter Datentyp eines Elementes in unserem Knoten
     */
    private static class Node<T> {
        T object;
        Node<T> prev;
        Node<T> next;

        public Node(@NonNull T value) {
            object = value;
        }
    }

    private class LinkedListIterator implements Iterator<T> {
        private Node<T> current = root;

        /**
         * Returns {@code true} if the iteration has more elements.
         * (In other words, returns {@code true} if {@link #next} would
         * return an element rather than throwing an exception.)
         *
         * @return {@code true} if the iteration has more elements
         */
        @Override
        public boolean hasNext() {
            return current != null;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         * @throws NoSuchElementException if the iteration has no more elements
         */
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T element = current.object;
            current = current.next;
            return element;
        }
    }

}
