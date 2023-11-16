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

package _60math;

import static _98stdlib.StdIn.readLine;
import static _98stdlib.StdOut.print;
import static _98stdlib.StdOut.println;

/**
 * Entwickeln Sie eine Konsolenanwendung, welche es erlaubt, Berechnungen mit
 * rationalen Zahlen durchzuführen. Schreiben Sie dazu eine Klasse {@code Calculator},
 * die hauptsächlich aus einer {@code main}-Methode besteht.
 * Beim Starten dieser Applikation soll der Benutzer wie folgt in der Konsole
 * Additionen mit rationalen Zahlen eingeben und ausführen k önnen.
 * Wie Sie im Beispiel sehen, beendet die Eingabe von q für "quit" die Ausführung
 * des Programms. Mögliche Eingabefehler können zu Exceptions und somit zu
 * Programmabbrüchen führen, diese können Sie jedoch ignorieren.
 */
public class Calculator {

    public static void main(String[] args) {

        boolean quit = false;
        while (!quit) {
            print("> ");
            String input = readLine();  // READ

            if (!input.equals("q")) {   // EVAL
                RationalNumber result = RationalNumber.evaluate(input);
                if (result != null) {
                    println(result);    // PRINT
                }
                continue;
            }

            println("Bye!");
            quit = true;
        }                               // LOOP
    }
}
