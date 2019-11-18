package ch04;

import ch03.Person;

public class ArrayLoop {

    private static int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};

    private static Person[] persons = {
            new Person("Peter", "Müller"),
            new Person("Alex", "Meier")
    };

    public static void main(String[] args) {

        int i;
        for (i = 0; i < persons.length; i++) {          // n Durchläufe
            System.out.println(persons[i]);
        }

        for (Person person : persons) {
            System.out.println(person);
        }

        int j = 100;
        while (j < persons.length) {                       // 0..n Durchläufe
            System.out.println(persons[j]);
            j++;
        }

        do {                                                //  1..n Durchläufe
            System.out.println(persons[j]);
            j++;
        } while (j < persons.length);


        char option = 'S';
        switch (option) {
            case 'A': {
                System.out.println("A");
                break;
            }
            case 'S': {
                System.out.println("S");
                break;
            }
            case 'L':
                System.out.println("L");
                break;
            default:
                System.out.println("Nichts");
                break;
        }

        System.out.println();

    }

}
