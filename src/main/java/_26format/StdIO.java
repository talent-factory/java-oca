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

package _26format;

public class StdIO {

    public static void main(String[] args) {

        int actual = StdIO.readInt("Bitte ganze Zahl eingeben: ");
        System.out.println(actual);

    }

    /**
     * Einlesen eines ganzzahligen Wertes. Der Benutzer wird so lange
     * aufgefordert einen Wert einzugeben, bis die Eingabe gültig ist.
     *
     * @param prompt Eingabeaufforderung
     * @return eingelesener, ganzzahliger Wert
     */
    public static int readInt(final String prompt) {
        int result;
        while (true) {
            StdOut.print(prompt);
            try {
                result = StdIn.readInt();
                break;
            } catch (Exception ignore) {
                // Intentionally empty
            }
        }
        return result;
    }
}
