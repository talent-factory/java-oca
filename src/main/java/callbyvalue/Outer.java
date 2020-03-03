package callbyvalue;

import inheritance.Employee;

public class Outer {

    public static void changeEmployee(Employee employee) {
        employee = new Employee("Peter");
    }

    public static void increment(Integer x) {
        System.out.println("pre: " + x);
        x += x;
        System.out.println("post: " + x);
    }

    public static void main(String[] args) {

//        Integer x = 5;
//        System.out.println(x);
//
//        increment(x);
//        System.out.println(x);

        Employee e = new Employee("Daniel");
        System.out.println(e);

        changeEmployee(e);
        System.out.println(e);

    }
}
