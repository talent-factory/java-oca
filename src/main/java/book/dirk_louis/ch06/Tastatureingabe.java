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

package book.dirk_louis.ch06;

import java.io.PrintStream;
import java.util.Scanner;

@SuppressWarnings("all")
public class Tastatureingabe {

    public static void main(String[] args) {

        PrintStream out = System.out;  // Console cons = System.console();

        Scanner in = new Scanner(System.in);

        try {
            out.print(" Geben Sie Ihren Nachnamen ein: ");
            String name = in.nextLine();

            out.print(" Geben Sie Ihr Alter ein      : ");
            int alter = in.nextInt();

            out.print("\n");
            out.printf(" %d Jahre?", alter);
            out.printf(" Hast du auch nicht geflunkert, %s?\n", name);
        } catch (Exception e) {
            System.err.println("\n Fehler! Zahleneingabe kann nicht eingelesen werden.");
        }
    }
}
