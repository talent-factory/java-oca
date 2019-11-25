package ch05;

@SuppressWarnings("WeakerAccess")
public class Mitarbeiter {

    protected int salary;
    private String lastName;
    private String firstName;

    Mitarbeiter(String lastname, String firstName, int salary) {
        this.lastName = lastname;
        this.firstName = firstName;
        this.salary = salary;
    }

    @SuppressWarnings("StringBufferReplaceableByString")
    public void printDate() {
//        System.out.println("\n");
//        System.out.println(" Name    : " + lastName);
//        System.out.println(" Vorname : " + firstName);
//        System.out.println(" Gehalt  : " + salary + " Euro");

        StringBuffer buffer = new StringBuffer();
        buffer
                .append("\n Name    : ").append(lastName)
                .append("\n Vorname : ").append(firstName)
                .append("\n Gehalt  : ").append(salary).append(" Euro");
        System.out.println(buffer);
    }

    public void increaseSalary(int increase) {
        salary += increase;
    }

    /*
     * Diese Methode muss durch jeder abhängige Methode (Spezialisierung)
     * implemenbtiert werden.
     */
    @SuppressWarnings("unused")
    public int getSalary() {
        return salary;
    }
}
