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

package _21function;

import org.apache.commons.codec.language.ColognePhonetic;

/**
 * Soundex ist ein phonetischer Algorithmus zur Indizierung von Wörtern und
 * Phrasen nach ihrem Klang in der englischen Sprache. Gleichklingende Wörter
 * sollen dabei zu einer identischen Zeichenfolge kodiert werden.
 * <p>
 *
 * @author <a href="mailto:daniel.senften@talent-factory.ch">Daniel Senften</a>
 * @see <a href="https://de.wikipedia.org/wiki/Soundex">Wikipedia</a>
 * @see <a href="https://howtodoinjava.com/algorithm/implement-phonetic-search-using-soundex-algorithm/">Implement Phonetic search using Soundex algorithm</a>
 */
@SuppressWarnings("all")
public class Soundex {

    protected static final String[] words = {
            "Sänften",  // S513
            "Senften",  // S513
            "Müller",   // M460
            "müller",   // M460
            "muller",   // M460
            "Mueller",  // M460
    };

    public static String encode(String s) {

        char[] x = s.toUpperCase().toCharArray();
        char firstLetter = x[0];

        for (int i = 0; i < x.length; i++) {
            switch (x[i]) {
                case 'B':
                case 'F':
                case 'P':
                case 'V':
                case 'W':
                    x[i] = '1';
                    break;
                case 'C':
                case 'G':
                case 'K':
                case 'Q':
                case 'X':
                case 'S':
                case 'Z':
                case 'ß':
                    x[i] = '2';
                    break;
                case 'D':
                case 'T':
                    x[i] = '3';
                    break;
                case 'L':
                    x[i] = '4';
                    break;
                case 'M':
                case 'N':
                    x[i] = '5';
                    break;
                case 'R':
                    x[i] = '6';
                    break;
                default:
                    x[i] = '0';
            }
        }

        StringBuilder output = new StringBuilder("" + firstLetter);
        for (int i = 1; i < x.length; i++)
            if (x[i] != x[i - 1] && x[i] != '0')
                output.append(x[i]);

        // Pad with 0's or truncate
        return output.append("0000").substring(0, 4);
    }

    public static void main(String[] args) {

        System.out.println("Eigene soundex() Funktion");
        for (String word : words) {
            System.out.format("%10s - %s%n", word, encode(word));
        }

        ColognePhonetic apache = new ColognePhonetic();

        System.out.println("\nUnd nun Kölner Phonetik");
        for (String word : words) {
            System.out.format("%10s - %s%n", word, apache.encode(word));
        }

    }
}
