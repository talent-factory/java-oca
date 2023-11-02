package ch03;

import _09inheritance.Employee;
import _09inheritance.Programmer;

@SuppressWarnings("all")
public class ArrayClass {

    public static void main(String[] args) {

        Employee[] arrayOfEmployees = {
                new Programmer("Billy", "Gates"),
                new Programmer("Steve", "Jobs")
        };

        int i = 34;

        double[] value = {1, 2, 3};


        float[] b = new float[10];
        byte c[] = new byte[10];

        c[0] = 5;

        b[0] = 42;
        b[1] = 52;

        System.out.println("Done.");
    }

}
