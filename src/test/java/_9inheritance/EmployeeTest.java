package _9inheritance;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {

    private Employee employee;

    @Test
    @DisplayName("Employee(\"Daniel\", 4711)")
    public void testConstructor() {
        employee = new MyEmployee("Daniel", 4711);

        assertEquals("Daniel", employee.getName());
        assertEquals(4711, employee.getEmployeeNumber());
    }

    @Test
    @DisplayName("Employee.counter")
    public void testCounter() {
        employee = new MyEmployee("Daniel", 4712);
        assertEquals(2, Employee.getCounter());

        employee = new MyEmployee("Daniel", 4713);
        assertEquals(3, Employee.getCounter());
    }

    @Test
    @DisplayName("Check for duplicate numbers")
    public void testDuplicates() {
        employee = new MyEmployee("Daniel", 4714);
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> employee = new MyEmployee("Daniel", 4714));
        assertEquals("EmployeeNumber already used", exception.getMessage());
    }

    public static class MyEmployee extends Employee {

        public MyEmployee(String name, int employeeNumber) {
            super(name, employeeNumber);
        }

        @Override
        public void raiseSalary() {

        }
    }

}
