package inheritance;

public class Employee {

    static int counter = 0;

    private String name;
    private String address;
    private String phone;
    private float experience;

    static {
        counter++;
        System.out.println("Initializing Employee");
    }

    public Employee(String name) {
        this.name = name;
        System.out.println("Employee #" + counter + " initialized: " + name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }

}
