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

public class IfTest {
    public static void main(String[] args) {
        // Dieses Beispiel demonstriert verschachtelte if-else Kontrollstrukturen
        
        // Verwendung von Variablen anstelle von konstanten Bedingungen
        boolean outerCondition = args.length >= 0; // Immer wahr, aber keine konstante Bedingung
        
        if (outerCondition) {
            System.out.println("Der äußere if-Block wird ausgeführt, wenn outerCondition wahr ist");
            
            // Verwendung einer Variable für die innere Bedingung
            boolean innerCondition = args.length > 5; // Abhängig von der Länge der Argumente
            
            if (innerCondition) {
                System.out.println("a - Dieser Text wird ausgegeben, wenn innerCondition wahr ist");
            } else {
                System.out.println("b - Dieser Text wird ausgegeben, wenn innerCondition falsch ist");
            }
            
            // Demonstration einer weiteren Bedingung mit sinnvoller Variable
            boolean isEvenNumberOfArgs = args.length % 2 == 0;
            System.out.println("Anzahl der Argumente ist " + 
                    (isEvenNumberOfArgs ? "gerade" : "ungerade"));
        }
        
        // Hinweis zur Vermeidung von Dead Code
        System.out.println("\nHinweis: Verwende immer Variablen anstelle von konstanten"
                + "\nBedingungen (true/false), um Dead Code zu vermeiden.");
    }
}
