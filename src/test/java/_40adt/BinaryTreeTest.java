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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    private BinaryTree<Integer> tree;

    @BeforeEach
    void setUp() {
        tree = new BinaryTree<>();
    }

    @Test
    @DisplayName("add(null)")
    void addNull() {

        Exception exception = assertThrows(NullPointerException.class, () -> {
            //noinspection DataFlowIssue
            tree.add(null);
        });

        String expectedMessage = "element is marked non-null but is null";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    @DisplayName("add(1)")
    void addOneValue() {
        int[] values = {1};
        addValues(values);

        assertEquals(values.length, tree.size());
        checkValues(values);
    }

    @Test
    @DisplayName("add(1, 2)")
    void addTwoValues() {
        int[] values = {1, 2};
        addValues(values);

        assertEquals(values.length, tree.size());
        checkValues(values);
    }

    @Test
    @DisplayName("add(<multiple values>)")
    void add() {
        int[] values = {6, 4, 8, 3, 5, 7, 9};
        addValues(values);

        assertEquals(values.length, tree.size());
        checkValues(values);
    }

    @Test
    @DisplayName("add(5, 2, 3)")
    void addThreeValues() {
        int[] values = {5, 2, 3};
        addValues(values);

        assertEquals(values.length, tree.size());
        checkValues(values);
    }

    /**
     * Hinzufügen einer Liste von Werten.
     *
     * @param values hinzuzufügende Werte
     */
    private void addValues(int... values) {
        for (int value : values) {
            tree.add(value);
        }
    }

    /**
     * Überprüft das Vorhandensein aller Werte in der Liste.
     *
     * @param values zu prüfende Liste
     */
    private void checkValues(int... values) {
        for (int value : values) {
            assertTrue(tree.contains(value));
        }
    }

}
