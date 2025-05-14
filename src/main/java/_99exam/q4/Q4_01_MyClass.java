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

public class Q4_01_MyClass {
    public static void main(String[] args) {
        int[] arr = new int[5];
        byte b = 4;
        char c = 'c';
        long longVar = 10; // 64-bit integer type

        arr[0] = b;  // byte can be implicitly cast to int
        arr[1] = c;  // char can be implicitly cast to int
        // Demonstration der expliziten Typumwandlung (Casting)
        arr[3] = (int)longVar;  // Explizites Casting von long zu int
        System.out.println("longVar als long: " + longVar);
        System.out.println("longVar als int (nach Casting): " + (int)longVar);

        System.out.println(arr[0] + arr[1] + arr[2] + arr[3]);
    }
}
