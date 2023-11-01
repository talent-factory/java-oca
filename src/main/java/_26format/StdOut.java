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

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public final class StdOut {

    /**
     * Wird für die Ausgabe verwendet.
     */
    private static final PrintWriter out;

    static {
        out = new PrintWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8), true);
    }

    /**
     * Der Zugriff ist nur über die statischen Methoden möglich.
     */
    private StdOut() {
    }

    /**
     * Beendet die aktuelle Zeile durch Ausgabe der Zeilentrennzeichenfolge.
     */
    public static void println() {
        out.println();
    }

    /**
     * Druckt ein Objekt in diesen Ausgabestrom und beendet dann die Zeile.
     *
     * @param object Auszugebendes Objekt
     */
    public static void println(final Object object) {
        out.println(object);
    }

    /**
     * Leert die Standardausgabe.
     */
    public static void print() {
        out.flush();
    }

    /**
     * Schreibt ein Objekt auf die Standardausgabe und leert anschliessenddie Standardausgabe.
     *
     * @param object Auszugebendes Objekt
     */
    public static void print(final Object object) {
        out.print(object);
        out.flush();
    }
}
