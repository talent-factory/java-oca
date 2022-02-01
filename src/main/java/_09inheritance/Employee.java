package _09inheritance;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.java.Log;

import java.util.HashSet;
import java.util.Set;

@Log
@ToString(callSuper = true)
public abstract class Employee extends Person {

    /**
     * Diese Menge wird zur Überprüfung bereits vorhandener Mitarbeiternummern
     * verwendet.
     */
    private static final Set<Integer> usedEmployeeNumbers = new HashSet<>();

    /**
     * Wie viele Objekte haben wir instanziiert?
     */
    @Getter
    static int counter = 0;

    /*
     * Dieser statische Initializerblock wird nur 1x ausgeführt, nachdem die
     * Klasse geladen wurde.
     */
    static {
        log.info("Initializing Employee");
    }

    @Getter
    private final int employeeNumber;

    @Getter
    @Setter
    protected double salary;

    public Employee(String name, int employeeNumber) {
        setName(name);
        if (usedEmployeeNumbers.contains(employeeNumber))
            throw new IllegalArgumentException("EmployeeNumber already used");

        this.employeeNumber = employeeNumber;
        usedEmployeeNumbers.add(employeeNumber);
        counter++;
        log.info("Employee #" + counter + " initialized: " + name);
    }

    /**
     * Der Mitarbeiter bekommt eine Lohnerhöhung, wobei die Implementations selbst
     * in den jeweiligen Subklassen implementiert wird. Mit dieser Funktion zeigen wir
     * eine wichtige Funktionalität:
     * <a href="https://de.wikipedia.org/wiki/Polymorphie_(Programmierung)">Polimorphie</a>.
     */
    public abstract void raiseSalary();
}
