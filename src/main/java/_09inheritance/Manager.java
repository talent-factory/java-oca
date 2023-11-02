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

import lombok.ToString;

import java.time.LocalDate;
import java.util.Set;
import java.util.TreeSet;

@SuppressWarnings("all")
@ToString(callSuper = true)
public class Manager extends Employee implements Interviewer, Trainable {

    private final Set<Employee> employees = new TreeSet<>();

    public Manager(String firstName, String lastName, LocalDate birthDate) {
        super(firstName, lastName, birthDate);
    }

    public void reportProjectStatus() {
    }

    @Override
    public void conductInterview() {
        System.out.println("Manager: conductInterview()");
    }

    @Override
    public void attendTraining() {
        System.out.println("Manager: attendTraining()");
    }

    @Override
    public String print() {
        return ("I am " + this);
    }

    /**
     * Der Mitarbeiter bekommt eine Lohnerhöhung, wobei die Implementations selbst
     * in den jeweiligen Subklassen implementiert wird. Mit dieser Funktion zeigen wir
     * eine wichtige Funktionalität:
     * <a href="https://de.wikipedia.org/wiki/Polymorphie_(Programmierung)">Polimorphie</a>.
     */
    @Override
    public void raiseSalary() {
        salary *= 1.5;
    }

    /**
     * Hinzufügen eines neuen Mitarbeiters.
     *
     * @param employee neuer Mitarbeiter
     */
    public void add(Employee employee) {
        employees.add(employee);
    }

}
