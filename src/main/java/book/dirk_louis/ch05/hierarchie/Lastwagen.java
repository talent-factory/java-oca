package book.dirk_louis.ch05.hierarchie;

public class Lastwagen extends Fahrzeug {

    private double ladeVolumen;
    
    /**
     * Konstruktor mit Standardwerten für Fahrzeug und spezifischem Ladevolumen
     * @param ladeVolumen Ladevolumen in Kubikmetern
     */
    public Lastwagen(double ladeVolumen) {
        super(6, 7500.0, 90.0); // Standard-LKW: 6 Räder, 7.5 Tonnen, 90 km/h
        this.ladeVolumen = ladeVolumen;
    }
    
    /**
     * Standard-Konstruktor mit Standardwerten
     */
    public Lastwagen() {
        this(40.0); // Standard-Ladevolumen: 40 Kubikmeter
    }
    
    /**
     * Getter für das Ladevolumen
     * @return Ladevolumen in Kubikmetern
     */
    public double getLadeVolumen() {
        return ladeVolumen;
    }
    
    /**
     * Setter für das Ladevolumen
     * @param ladeVolumen Neues Ladevolumen in Kubikmetern
     */
    public void setLadeVolumen(double ladeVolumen) {
        this.ladeVolumen = ladeVolumen;
    }
    
    /**
     * Berechnet die maximale Zuladung in Kilogramm basierend auf dem Ladevolumen
     * und einem angenommenen Durchschnittsgewicht pro Kubikmeter
     * @param gewichtProKubikmeter Durchschnittsgewicht pro Kubikmeter in kg
     * @return Maximale Zuladung in kg
     */
    public double berechneMaximaleZuladung(double gewichtProKubikmeter) {
        return ladeVolumen * gewichtProKubikmeter;
    }
    
    /**
     * Überschreibt die Methode zur Anzeige der Fahrzeug-Informationen
     */
    @Override
    public void zeigeInformationen() {
        super.zeigeInformationen();
        System.out.println("Ladevolumen: " + ladeVolumen + " m³");
    }
}
