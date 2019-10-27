package chap04;

import chap03.Mitarbeiter;

@SuppressWarnings("ForLoopReplaceableByForEach")
public class MitarbeiterVerwaltung {

    public static void main(String[] args) {
        Mitarbeiter[] personalliste = new Mitarbeiter[4];

        personalliste[0] = new Mitarbeiter("Marx", "Groucho", 8000);
        personalliste[1] = new Mitarbeiter("Marx", "hico", 7000);
        personalliste[2] = new Mitarbeiter("Marx", "Harpo", 7000);
        personalliste[3] = new Mitarbeiter("Marx", "Zeppo", 7000);

        // alle Mitarbeiter ausgeben
        for (int i = 0; i < personalliste.length; i++)
            personalliste[i].datenAusgeben();
    }
}
