package classes;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Diese Klasse realisiert eine Adresse einer natürlichen Person
 */
@Data
public class Address extends Object {

    // Eigenschaften der Klasse 'Address'
    private String type;
    private String strasse;
    private int hausnummer;
    private int postleitzahl;
    private String wohnort;
}
