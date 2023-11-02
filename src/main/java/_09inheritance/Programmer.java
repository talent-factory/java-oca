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

package _09inheritance;

import _98stdlib.StdOut;
import lombok.extern.log4j.Log4j2;

import java.time.LocalDate;

@Log4j2
@SuppressWarnings("all")
public class Programmer extends Employee {

    static {
        System.out.println("Initializing Programmer");
    }

    private String[] programmingLanguages;

    public Programmer(String firstName, String lastName) {
        super(firstName, lastName);
    }

    public Programmer(String firstName, String lastName, LocalDate birthDate) {
        super(firstName, lastName, birthDate);
        log.info("Programmer instantziated");
    }

    public Programmer(String firstName, String lastName, LocalDate birthDate, String[] programmingLanguages) {
        this(firstName, lastName, birthDate);
        this.programmingLanguages = programmingLanguages;
    }

    /**
     * Der Mitarbeiter bekommt eine Lohnerhöhung, wobei die Implementations selbst
     * in den jeweiligen Subklassen implementiert wird. Mit dieser Funktion zeigen wir
     * eine wichtige Funktionalität:
     * <a href="https://de.wikipedia.org/wiki/Polymorphie_(Programmierung)">Polimorphie</a>.
     */
    @Override
    public void raiseSalary() {
        salary *= 1.2;
    }

    public void writeCode() {
        StdOut.println("Write code..");
    }


}
