package ch07;

import _09inheritance.Employee;
import _09inheritance.Programmer;

import java.util.*;

@SuppressWarnings("all")
public class ArrayExample {

    public static void main(String[] args) {

        Map<Integer, Employee> map = new HashMap<>();

        List<Employee> list = new ArrayList<>();

//        list.add(5711);
//        list.add("Daniel");
        list.add(new Programmer("Daniel", "Senften"));

        for (Object object: list)
            System.out.println(object);
    }
}
