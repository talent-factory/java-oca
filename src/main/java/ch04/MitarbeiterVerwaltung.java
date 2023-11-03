package ch04;

import _09inheritance.Employee;
import _09inheritance.Programmer;

@SuppressWarnings("ForLoopReplaceableByForEach")
public class MitarbeiterVerwaltung {

    public static void main(String[] args) {

        Employee[] personalliste = new Employee[4];

        personalliste[0] = new Programmer("Marx", "Groucho");
        personalliste[1] = new Programmer("Marx", "hico");
        personalliste[2] = new Programmer("Marx", "Harpo");
        personalliste[3] = new Programmer("Marx", "Zeppo");

        // alle Mitarbeiter ausgeben
        for (int i = 0; i < personalliste.length; i++)
            System.out.println(personalliste[i]);
    }
}
