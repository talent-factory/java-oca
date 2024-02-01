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

/**
 * Represents a sorted static array data structure.
 *
 * @param <T> the type of elements held in this array, must implement Comparable interface
 */
@SuppressWarnings("all")
public class SortedStaticArray<T extends Comparable<T>> extends StaticArray<T> {

    /**
     * Adds an element to the SortedStaticArray.
     *
     * @param element the element to be added
     */
    @Override
    public void add(T element) {

        if (arrayIndex >= array.length) {
            super.resizeArray();
        }

        int index = 0;
        for (; index < arrayIndex; index++) {
            T currentElement = (T) array[index];
            if (currentElement.compareTo(element) > 0) {
                for (int j = arrayIndex; j > index; j--) {
                    array[j] = array[j-1];
                }
                array[index] = element;
                arrayIndex++;
                return;
            }
        }

        // Das Ende des Arrays ist erreicht
        array[index] = element;
        arrayIndex++;

    }
}
