package _40adt;

import lombok.NonNull;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Iterator;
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
    public boolean add(T element) {
        Objects.requireNonNull(element, "Null values are not allowed.");

        if (isEmpty()) {
            root = new Node<>(element);
            size++;
            return true;
        }

        int cmp;
        Node<T> parent, current = root;
        do {
            cmp = current.object.compareTo(element);
            if (cmp == 0) return false; // ignore identical objects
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
        return true;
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
        Node<T> prev, next;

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
         * @throws java.util.NoSuchElementException if the iteration has no more elements
         */
        @Override
        public T next() {
            T element = current.object;
            current = current.next;
            return element;
        }
    }

}
