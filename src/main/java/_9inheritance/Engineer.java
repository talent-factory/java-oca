package _9inheritance;

import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@ToString(callSuper = true)
public class Engineer extends Employee {

    private final List<String> skills = new ArrayList<>();

    public Engineer(String name, int employeeNumber) {
        super(name, employeeNumber);
    }

    @Override
    public void raiseSalary() {
        super.setSalary(super.getSalary() * 1.1);
    }

    public void add(String skill) {
        skills.add(skill);
    }

}
