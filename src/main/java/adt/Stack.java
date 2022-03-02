package adt;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Stack<T extends Comparable<T>> implements Buffer<T> {

    private final List<T> list = new ArrayList<>();

    /**
     * Hinzufügen eines neuen Elementes in unserem Buffer.
     *
     * @param element hinmzuzufügendes Element
     */
    @Override
    public void add(T element) {
        list.add(element);
    }

    /**
     * Entfernen des letzten Elementes aus unserer Datenstruktur.
     *
     * @return gelöschtes Element oder {@code null}, falls der Buffer leer ist
     */
    @Override
    public T remove() {
        return list.isEmpty() ? null : list.remove(list.size() - 1);
    }

    /**
     * Liefert die aktuelle Grösse des Buffers,
     *
     * @return aktuelle Grösse
     */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Returns an iterator over elements of type {@code T}.
     *
     * @return an Iterator.
     */
    @Override
    public Iterator<T> iterator() {
        return new StackIterator();
    }

    private class StackIterator implements Iterator<T> {

        private int current = list.size() - 1;

        /**
         * Returns {@code true} if the iteration has more elements.
         * (In other words, returns {@code true} if {@link #next} would
         * return an element rather than throwing an exception.)
         *
         * @return {@code true} if the iteration has more elements
         */
        @Override
        public boolean hasNext() {
            return !list.isEmpty();
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         */
        @Override
        public T next() {
            return list.remove(current--);
        }
    }

}
