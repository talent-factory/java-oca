package ch07;

import _09inheritance.Employee;
import _09inheritance.Programmer;
import lombok.extern.java.Log;

import java.util.Set;
import java.util.TreeSet;

@Log
public class SetExample {

    public static void main(String[] args) {

        Set<Employee> employees = new TreeSet<>();

        employees.add(new Programmer("Daniel", "Müller"));
        employees.add(new Programmer("Peter", "Müller"));

        for (Employee employee : employees) {
            log.info(employee.toString());
        }

    }
}
