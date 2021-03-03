package inheritance;

public class Employee extends Person {

    static int counter = 0;


    private float experience;

    static {
        counter++;
        System.out.println("Initializing Employee");
    }

    public Employee(String name) {
        setName(name);
        System.out.println("Employee #" + counter + " initialized: " + name);
    }

}
