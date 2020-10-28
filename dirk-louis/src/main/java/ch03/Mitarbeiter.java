package ch03;

@SuppressWarnings({"SameParameterValue", "unused"})
public class Mitarbeiter {

    private final String lastName;
    private final String firstName;
    protected int salary;

    public Mitarbeiter(String lastName, String firstName,
                       int salary) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.salary = salary;
    }

    public void datenAusgeben() {
        System.out.println("\n");
        System.out.println("Name   : " + lastName);
        System.out.println("Vorname: " + firstName);
        System.out.println("Gehalt : CHF " + salary + ".--");
    }

    public void increaseSalary(int increase) {
        salary += increase;
    }
}
