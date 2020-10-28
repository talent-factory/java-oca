package ch03;

@SuppressWarnings({"SameParameterValue", "unused"})
public class Mitarbeiter {

    private final String lastName;
    private final String firstName;
    protected int salary;

    public Mitarbeiter(String name, String vorname,
                       int gehalt) {
        lastName = name;
        firstName = vorname;
        salary = gehalt;
    }

    public void datenAusgeben() {
        System.out.println("\n");
        System.out.println(" Name    : " + lastName);
        System.out.println(" Vorname : " + firstName);
        System.out.println(" Gehalt  : " + salary + " Euro");
    }

    public void gehaltErhoehen(int erhoehung) {
        salary += erhoehung;
    }
}
