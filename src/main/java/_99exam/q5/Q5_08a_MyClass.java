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

package _99exam.q5;

public class Q5_08a_MyClass {
    public static void main(String[] args) {
        int i = 0;
        
        // Loop 1: Empty body with semicolon - increments i from 0 to 10 without doing anything in the body
        System.out.println("Before first loop: i = " + i);
        for (; i < 10; i++) {
            // Empty body with proper braces instead of lone semicolon
        }
        System.out.println("After first loop: i = " + i);
        
        // Loop 2: Demonstration einer Schleife mit einer Iteration
        System.out.println("Before second loop: i = " + i);
        
        // Besser: Verwende eine klare Bedingung statt break
        i = 0;
        System.out.println("Inside second loop: i = " + i);
        i++; // Inkrement nach der Ausgabe
        
        System.out.println("After second loop: i = " + i);
        
        // Alternative mit for-Schleife mit klarer Bedingung
        System.out.println("Alternative mit for-Schleife:");
        for (int j = 0; j < 1; j++) { // Genau eine Iteration
            System.out.println("  Iteration " + j);
        }
        
        // Loop 3: Increment in the body instead of the update statement
        System.out.println("Before third loop: i = " + i);
        for (i = 0; i < 10; ) {
            System.out.println("Inside third loop: i = " + i);
            i++; // Increment happens in the body
        }
        System.out.println("After third loop: i = " + i);
        
        // Loop 4: Demonstration verschiedener For-Schleifentypen
        System.out.println("Before fourth loop: i = " + i);
        
        // Beispiel für eine kontrollierte Schleife anstelle einer Endlosschleife
        System.out.println("Kontrollierte Schleife statt Endlosschleife:");
        for (int j = 0; j < 1; j++) { // Ersetzt die potenzielle Endlosschleife
            System.out.println("  Durchlauf " + j);
        }
        
        // HINWEIS: Die folgenden Schleifentypen sind nur zu Demonstrationszwecken
        // und würden in echtem Code anders implementiert werden:
        
        // 1. For-Schleife ohne Initialisierung: for(;bedingung;inkrement)
        // 2. For-Schleife ohne Bedingung: for(init;;inkrement) - potenziell endlos
        // 3. For-Schleife ohne Inkrement: for(init;bedingung;) - Inkrement im Body
        // 4. For-Schleife ohne alle Teile: for(;;) - klassische Endlosschleife
        
        System.out.println("Nach allen Schleifen: i = " + i);
    }
}
