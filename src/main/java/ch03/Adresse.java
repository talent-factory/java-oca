package ch03;

import lombok.Data;

/**
 * Diese Klasse realisiert eine Adresse einer natuerlichen Person
 */
@Data
public class Adresse {
    private String name;
    private String strasse;
    private int hausnummer;
    private int postleitzahl;
    private String wohnort;
    private String mail;
    private String kommentar;
}

