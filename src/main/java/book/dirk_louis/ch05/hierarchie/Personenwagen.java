package book.dirk_louis.ch05.hierarchie;

public class Personenwagen extends Fahrzeug {

    private int anzahlPersonen;
    
    /**
     * Konstruktor mit Standardwerten für Fahrzeug und spezifischer Personenanzahl
     * @param anzahlPersonen Anzahl der Personen, die der Wagen transportieren kann
     */
    public Personenwagen(int anzahlPersonen) {
        super(4, 1500.0, 180.0); // Standard-PKW: 4 Räder, 1.5 Tonnen, 180 km/h
        this.anzahlPersonen = anzahlPersonen;
    }
    
    /**
     * Standard-Konstruktor mit Standardwerten
     */
    public Personenwagen() {
        this(5); // Standard-Personenanzahl: 5 Personen
    }
    
    /**
     * Getter für die Anzahl der Personen
     * @return Anzahl der Personen
     */
    public int getAnzahlPersonen() {
        return anzahlPersonen;
    }
    
    /**
     * Setter für die Anzahl der Personen
     * @param anzahlPersonen Neue Anzahl der Personen
     */
    public void setAnzahlPersonen(int anzahlPersonen) {
        this.anzahlPersonen = anzahlPersonen;
    }
    
    /**
     * Berechnet den Kraftstoffverbrauch pro Person in Litern pro 100 km
     * @param gesamtverbrauch Gesamtverbrauch des Fahrzeugs in Litern pro 100 km
     * @return Verbrauch pro Person in Litern pro 100 km
     */
    public double berechneVerbrauchProPerson(double gesamtverbrauch) {
        return gesamtverbrauch / anzahlPersonen;
    }
    
    /**
     * Überschreibt die Methode zur Anzeige der Fahrzeug-Informationen
     */
    @Override
    public void zeigeInformationen() {
        super.zeigeInformationen();
        System.out.println("Anzahl Personen: " + anzahlPersonen);
    }
}
