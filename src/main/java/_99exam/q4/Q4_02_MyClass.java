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

package _99exam.q4;

public class Q4_02_MyClass {
    public static void main(String[] args) {
        int[] arr1;
        int[] arr2 = new int[3];
        char[] arr3 = {'a', 'b'}; // Character array for demonstration
        
        arr1 = arr2; // Valid: both are int[] types
        // arr1 = arr3; // Error: incompatible types - char[] cannot be converted to int[]
        // Even though char can be cast to int, arrays are invariant in Java
        
        // Demonstration of how to use arr3 properly:
        System.out.println("arr3 contents: " + arr3[0] + ", " + arr3[1]);
        System.out.println(arr1[0] + ":" + arr1[1]);
    }
}
