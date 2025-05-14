package book.dirk_louis.ch04;

import book.dirk_louis.ch03.Mitarbeiter;

public class MitarbeiterVerwaltung {
    
    /**
     * Berechnet das Durchschnittsgehalt aller Mitarbeiter
     * 
     * @param mitarbeiter Array mit Mitarbeitern
     * @param anzahl Anzahl der Mitarbeiter
     * @return Durchschnittsgehalt als double
     */
    private static double berechneDurchschnittsgehalt(Mitarbeiter[] mitarbeiter, int anzahl) {
        double summe = 0.0;
        for (int i = 0; i < anzahl; i++) {
            summe += mitarbeiter[i].getSalary(); // Verwende die generierte Getter-Methode von Lombok
        }
        return summe / anzahl;
    }
    
    public static void main(String[] args) {
        int mitarbeiterzahl = 4;
        Mitarbeiter[] personalliste = new Mitarbeiter[mitarbeiterzahl];

        personalliste[0] = new Mitarbeiter("Marx", "Groucho", 8000);
        personalliste[1] = new Mitarbeiter("Marx", "Chico", 7000);
        personalliste[2] = new Mitarbeiter("Marx", "Harpo", 7000);
        personalliste[3] = new Mitarbeiter("Marx", "Zeppo", 7000);

        // Gesamtzahl der Mitarbeiter anzeigen
        System.out.println("Anzahl der Mitarbeiter: " + mitarbeiterzahl);
        System.out.println("Durchschnittliches Gehalt: " + berechneDurchschnittsgehalt(personalliste, mitarbeiterzahl) + " EUR");
        
        // alle Mitarbeiter ausgeben
        for (int i = 0; i < mitarbeiterzahl; i++) {
            System.out.println("Mitarbeiter " + (i + 1) + ":");
            personalliste[i].datenAusgeben();
        }
    }
}
