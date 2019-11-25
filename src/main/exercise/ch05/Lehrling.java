package ch05;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public final class Lehrling extends Mitarbeiter {

    int abgelegtePruefungen;

    // Konstruktor setzt die Anzahl der Pr�fungen auf 0
    Lehrling(String name, String vorname, int gehalt) {
        // den Konstruktor der Basisklasse aufrufen
        super(name, vorname, gehalt);

        // Initialisierung der eigenen Felder
        abgelegtePruefungen = 0;
    }

    @Override
    public int getSalary() {
        return salary;
    }
}
