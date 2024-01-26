/*
 * Released under MIT License
 *
 * Copyright (©) 2024. Daniel Senften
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

import org.jetbrains.annotations.NotNull;

import java.util.Iterator;

/**
 * A class that represents a static array data structure.
 *
 * @param <T> the type of elements held in this array
 */
@SuppressWarnings("unused")
public class StaticArray<T extends Comparable<T>> implements Buffer<T> {

    Object[] array;
    private int arrayIndex = 0;

    /**
     * Constructs a StaticArray with the specified initial size.
     *
     * @param initialSize the initial size of the array
     * @throws IllegalArgumentException if the initial size is less than or equal to 0
     */
    public StaticArray(int initialSize) {
        if (initialSize <= 0) throw new IllegalArgumentException("initialSize must be geater than 0");
        array = new Object[initialSize];
    }


    /**
     * Creates a new StaticArray with the default initial size of 10.
     */
    public StaticArray() {
        this(10);
    }

    /**
     * Returns the length of the array. Will be used by testclasse only.
     *
     * @return the length of the array.
     */
    int getLength() {
        return array.length;
    }


    /**
     * Removes the element at the specified position in the array.
     *
     * @param position the position of the element to be removed
     * @return the element that was removed
     */
    @SuppressWarnings("unchecked")
    public T remove(int position) {
        T value = (T) array[position];

        for (int i = position; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }

        if (position == array.length - 1) array[position] = null;

        arrayIndex--;
        return value;
    }

    /**
     * Resizes the array by creating a new array with double the length and copying
     * the elements from the old array to the new array.
     */
    private void resizeArray() {
        Object[] newArray = new Object[array.length * 2];

        System.arraycopy(array, 0, newArray, 0, array.length);
        array = newArray;
    }

    /**
     * Adds an element to the StaticArray.
     *
     * @param element the element to be added
     */
    @Override
    public void add(T element) {
        if (arrayIndex >= array.length) {
            resizeArray();
        }
        array[arrayIndex++] = element;
    }

    /**
     * Removes the first element from the array.
     *
     * @return the element that was removed
     */
    @Override
    public T remove() {
        return remove(0);
    }

    /**
     * Returns the current size of the array.
     *
     * @return the current size of the array
     */
    @Override
    public int size() {
        return arrayIndex;
    }

    /**
     * Returns an iterator over the elements in the StaticArray.
     *
     * @return an iterator over the elements in the StaticArray
     */
    @Override
    public @NotNull Iterator<T> iterator() {
        return new StaticArrayIterator();
    }

    /**
     * An iterator implementation for the StaticArray class.
     * This iterator allows iterating over the elements in the StaticArray class.
     * It implements the Iterator interface and provides methods to check if
     * there are more elements and to retrieve the next element.
     */
    private class StaticArrayIterator implements Iterator<T> {

        private int iteratorIndex = 0; // Aktuelle Position in unserem Array

        /**
         * Returns {@code true} if there are more elements in the iterator.
         * {@code false} otherwise.
         *
         * @return {@code true} if there are more elements in the iterator,
         * {@code false} otherwise.
         */
        @Override
        public boolean hasNext() {
            return arrayIndex != iteratorIndex;
        }

        /**
         * Retrieves the next element from the iterator.
         *
         * @return the next element in the iterator
         */
        @Override
        @SuppressWarnings("unchecked")
        public T next() {
            return (T) array[iteratorIndex++];
        }
    }
}
