package ch05;

public class Chef extends Mitarbeiter {
    // keine Erweiterungen

    // Konstruktor von Chef ruft nur den Konstruktor
    // der Basisklasse auf
    Chef(String lastName, String firstName, int salary) {
        super(lastName, firstName, salary);
    }

    // beim Gehalt erhöht der Chef mehr
    public void increaseSalary(int increase) {
        salary += 2 * increase;
    }

    @Override
    public int getSalary() {
        return salary;
    }
}
