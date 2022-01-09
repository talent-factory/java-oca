package _9inheritance;

@SuppressWarnings("all")
public class Programmer extends Employee {

    private String[] programmingLanguages;

    static {
        System.out.println("Initializing Programmer");
    }

    public Programmer(String name, int employeeNumber) {
        super(name, employeeNumber);
        System.out.println("Programmer instantziated");
    }

    public Programmer(String name, String[] programmingLanguages, int employeeNumber) {
        super(name, employeeNumber);
        this.programmingLanguages = programmingLanguages;
        System.out.println("Programmer instantziated");
    }

    public static void main(String[] args) {
    }

    public void writeCode() {
    }

    @Override
    public void raiseSalary() {

    }
}
