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
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.Stack;

public class BinaryTree<T extends Comparable<T>> implements Buffer<T> {

    private Node<T> root;
    private int size;

    /**
     * @param element hinzuzufügendes Element
     */
    @Override
    public void add(@NonNull T element) {
        root = add(root, element);
    }

    private Node<T> add(Node<T> node, T element) {

        if (node == null) {
            node = new Node<>(element);
            size++;
            return node;
        }

        if (element.compareTo(node.payload) < 0) {
            node.left = add(node.left, element);
        } else {
            node.right = add(node.right, element);
        }

        return node;
    }

    /**
     * @return
     */
    @Override
    public T remove() {
        return null;
    }

    /**
     * @return
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * @return
     */
    @NotNull
    @Override
    public Iterator<T> iterator() {
        return new InorderIterator();
    }

    /**
     * Repräsentiert einen einzelnen Knoten in unserem binären Baum.
     *
     * @param <T> konkreter Datentyp eines Elementes in unserem Knoten
     */
    private static class Node<T> {

        T payload;
        Node<T> left;
        Node<T> right;

        public Node(@NonNull T value) {
            payload = value;
        }

    }

    private class InorderIterator implements Iterator<T> {

        private final Stack<T> stack = new Stack<>();

        public InorderIterator() {
            inorder(root);
        }

        private void inorder(Node<T> node) {
            if (node != null) {
                inorder(node.right);
                stack.push(node.payload);
                inorder(node.left);
            }
        }

        /**
         * @return
         */
        @Override
        public boolean hasNext() {
            return !stack.empty();
        }


        /**
         * @return
         */
        @Override
        public T next() {
            return stack.pop();
        }
    }
}
