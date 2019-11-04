package chap03;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@SuppressWarnings("all")
@Getter
@Setter
@ToString
public class Employee {

    private String lastName = "<not yet defined>";
    private String firstName = "<not yet defined>";
    private String address;
    private int salary;

    public Employee() {

    }

    public Employee(String lastName, String firstName, int salary) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.salary = salary;
    }

    public void increaseSalary(int increase) {
        salary += increase;
    }
}
