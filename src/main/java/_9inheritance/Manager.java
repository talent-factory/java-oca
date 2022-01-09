package _9inheritance;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("all")
public class Manager extends Employee implements Interviewer, Trainable {

    private final List<Employee> employees = new ArrayList<>();

    public Manager(String name, int employeeNumber) {
        super(name, employeeNumber);
    }

    public void reportProjectStatus() {
    }

    @Override
    public void conductInterview() {
        System.out.println("Manager: conductInterview()");
    }

    @Override
    public void attendTraining() {
        System.out.println("Manager: attendTraining()");
    }

    @Override
    public String print() {
        return ("I am " + this);
    }

    @Override
    public void raiseSalary() {
        super.setSalary(super.getSalary() * 1.1);
    }

    /**
     * Hinzufügen eines neuen Mitarbeiters.
     *
     * @param employee neuer Mitarbeiter
     */
    public void add(Employee employee) {
        employees.add(employee);
    }

}
