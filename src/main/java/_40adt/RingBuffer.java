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

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Implementation eines RungBuffers
 */
public class RingBuffer<T extends Comparable<T>> implements Buffer<T> {

    /**
     * Speicherstruktur für unseren RingBuffer. Jede Position dieser Struktur
     * ist entweder mit einem gültigen Element oder dem Wert {@code null}
     * gefüllt, falls kein Element an dieser Position gefüllt wurde.
     */
    private Object[] buffer;


    private int rear = 0;
    private int front = 0;
    private int size = 0;


    /**
     * Erstellen eines neuen RingBuffer mit einer initialen Kapazität von {@code 1'000}
     * Elementen.
     */
    public RingBuffer() {
        this(1_000);
    }

    /**
     * Erstellen eines neuen RinBuffer mit der vorgegebenen Kapazität
     *
     * @param capacity gewünschte Grösse des RingBuffers
     * @throws IllegalArgumentException wenn {@code capacity < 1}
     */
    public RingBuffer(final int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        buffer = new Object[capacity];
    }

    /**
     * Hinzufügen eins neuen Elementes in der Datenstruktur. Elemente mit dem
     * Wert {@code null} werden nicht akzeptiert.
     *
     * @param element hinzuzufügendes Element
     * @throws NullPointerException wenn {@code element == null}
     */
    @Override
    public void add(T element) {
        Objects.requireNonNull(element);
        if (size == buffer.length) {
            expandBuffer();
        }
        buffer[rear] = element;
        rear = increment(rear);
        size++;
    }

    /**
     * Vergrössern des Datenspeichers. Bei jedem Aufruf dieser Methode wird
     * die Grösse des aktuellen Datenspeichers verdoppelt. Gleichzeitig
     * muss natürlich der alten Datenspeicher in die neue Struktur umkopiert werden,
     * wobei die Werte von {@code front} und {@code rear} entsprechend
     * berücksichtigt und angepasst werden müssen.
     */
    private void expandBuffer() {
        Object[] newBuffer = new Object[buffer.length * 2];
        for (int i = 0; i < size; i++) {
            newBuffer[i] = buffer[(front + i) % buffer.length];
        }
        buffer = newBuffer;
        front = 0;
        rear = size;
    }

    /**
     * Inkrementiert den angegebenen Wert unter Berücksichtigung der maximalen
     * Grösse der Datenstruktur.
     *
     * @param value zu inkrementierender Wert
     * @return inkrementierter Wert
     */
    private int increment(int value) {
        return (value + 1) % buffer.length;
    }

    /**
     * Entfernen des nächsten Elementes aus unserer FIFO Queue.
     *
     * @return das soeben gelöschte Element
     */
    @SuppressWarnings("unchecked")
    @Override
    public T remove() {
        T value = (T) buffer[front];
        buffer[front] = null;
        front = increment(front);
        size--;
        return value;
    }

    /**
     * Aktuelle Grösse resp. Anzahl Elemente im Buffer
     *
     * @return Anzahl Elemente im Buffer
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Liefert die aktuelle Kapazität des RingBuffers. Die Sichtbarkeit der
     * Funktion ist absichtlich auf <i>package visibility</i> gesetzt, damit
     * wir in den Testfällen darauf Zugriff haben.
     *
     * @return aktuelle Kapazität des RingBuffers
     */
    int getCapacity() {
        return buffer.length;
    }

    /**
     * Liefert die Spitze des RingBuffers. Das Element an dieser Position ist
     * jeweils das nächste Element des RingBuffers, welches beim Aufruf der
     * Funktion {@link #remove()} zurückgegeben wird.
     * <p>
     * Die Sichtbarkeit der Funktion ist absichtlich auf <i>package visibility</i>
     * gesetzt, damit wir in den Testfällen darauf Zugriff haben.
     *
     * @return Position des nächsten Elementes
     */
    int getFront() {
        return front;
    }

    /**
     * Liefert das Ende des RingBuffers. An dieser Position wird jeweils das
     * nächste Element des RingBuffers eingefügt.
     * <p>
     * Die Sichtbarkeit der Funktion ist absichtlich auf <i>package visibility</i>
     * gesetzt, damit wir in den Testfällen darauf Zugriff haben.
     *
     * @return Position, an welcher das Ende des RingBuffers eingefügt wird
     */
    int getRear() {
        return rear;
    }

    /**
     * Returns an iterator over elements of type {@code T}.
     *
     * @return an Iterator.
     */
    @Override
    public Iterator<T> iterator() {
        return new RingBufferIterator();
    }

    private class RingBufferIterator implements Iterator<T> {
        private int localSize = size;
        private int current = front;

        /**
         * Returns {@code true} if the iteration has more elements.
         * (In other words, returns {@code true} if {@link #next} would
         * return an element rather than throwing an exception.)
         *
         * @return {@code true} if the iteration has more elements
         */
        @Override
        public boolean hasNext() {
            return localSize > 0;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         * @throws NoSuchElementException if the iteration has no more elements
         */
        @SuppressWarnings("unchecked")
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            localSize--;
            T result = (T) buffer[current];
            current = increment(current);
            return result;
        }
    }
}
