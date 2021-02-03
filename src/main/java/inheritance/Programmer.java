package inheritance;

public class Programmer extends Employee {

    private String[] programmingLanguages;

    static {
        System.out.println("Initializing Programmer");
    }

    public Programmer(String name) {
        super(name);
        System.out.println("Programmer instantziated");
    }

    public Programmer(String name, String[] programmingLanguages) {
        super(name);
        this.programmingLanguages = programmingLanguages;
        System.out.println("Programmer instantziated");
    }

    public static void main(String[] args) {
    }

    public void writeCode() {
    }

}
