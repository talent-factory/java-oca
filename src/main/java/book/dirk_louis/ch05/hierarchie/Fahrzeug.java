package book.dirk_louis.ch05.hierarchie;

public class Fahrzeug {

    private int anzahlRaeder;
    private double gewicht;
    private double maximaleGeschwindigkeit;

    // Konstruktor
    public Fahrzeug(int anzahlRaeder, double gewicht, double maximaleGeschwindigkeit) {
        this.anzahlRaeder = anzahlRaeder;
        this.gewicht = gewicht;
        this.maximaleGeschwindigkeit = maximaleGeschwindigkeit;
    }
    
    // Standard-Konstruktor
    public Fahrzeug() {
        // Standardwerte
        this.anzahlRaeder = 4;
        this.gewicht = 1000.0;
        this.maximaleGeschwindigkeit = 180.0;
    }
    
    // Getter und Setter
    public int getAnzahlRaeder() {
        return anzahlRaeder;
    }
    
    public void setAnzahlRaeder(int anzahlRaeder) {
        this.anzahlRaeder = anzahlRaeder;
    }
    
    public double getGewicht() {
        return gewicht;
    }
    
    public void setGewicht(double gewicht) {
        this.gewicht = gewicht;
    }
    
    public double getMaximaleGeschwindigkeit() {
        return maximaleGeschwindigkeit;
    }
    
    public void setMaximaleGeschwindigkeit(double maximaleGeschwindigkeit) {
        this.maximaleGeschwindigkeit = maximaleGeschwindigkeit;
    }
    
    // Methode zur Anzeige der Fahrzeug-Informationen
    public void zeigeInformationen() {
        System.out.println("Fahrzeug mit " + anzahlRaeder + " Rädern");
        System.out.println("Gewicht: " + gewicht + " kg");
        System.out.println("Maximale Geschwindigkeit: " + maximaleGeschwindigkeit + " km/h");
    }
}
