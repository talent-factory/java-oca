package ch05;

public class Junior extends Angestellter {

    Junior(String name, String vorname, int gehalt) {
        super(name, vorname, gehalt);
    }

    @Override
    public int getSalary() {
        return salary;
    }
}
