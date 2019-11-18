package ch05;

@SuppressWarnings("WeakerAccess")
public class Mitarbeiter {

    int salary;
    private String lastName;
    private String firstName;

    Mitarbeiter(String lastname, String firstName, int salary) {
        this.lastName = lastname;
        this.firstName = firstName;
        this.salary = salary;
    }

    public void printDate() {
        System.out.println("\n");
        System.out.println(" Name    : " + lastName);
        System.out.println(" Vorname : " + firstName);
        System.out.println(" Gehalt  : " + salary + " Euro");
    }

    public void increaseSalary(int increase) {
        salary += increase;
    }

}
