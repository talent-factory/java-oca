package book.dirk_louis.ch04.zinsen;

public class Zinsberechnung0 {
    public static void main(String[] args) {
        double startkapital = 15000;
        double zinssatz = 3.5;
        double laufzeit = 7;  // Laufzeit in Jahren
        double endkapital;

        // Berechnung des Endkapitals mit Schleife unter Verwendung der Laufzeit-Variable
        System.out.println("Startkapital: " + startkapital + " Euro");
        System.out.println("Zinssatz: " + zinssatz + "%");
        System.out.println("Laufzeit: " + (int)laufzeit + " Jahre");
        System.out.println();
        
        System.out.println("Entwicklung des Kapitals über die Zeit:");
        for (int jahr = 1; jahr <= laufzeit; jahr++) {
            endkapital = startkapital * Math.pow((1 + zinssatz / 100), jahr);
            System.out.println(" Nach " + jahr + ". Jahr: " + (int) endkapital + " Euro");
        }
        
        // Berechnung des Gesamtgewinns
        double gewinn = startkapital * Math.pow((1 + zinssatz / 100), laufzeit) - startkapital;
        System.out.println();
        System.out.println("Gesamtgewinn nach " + (int)laufzeit + " Jahren: " + (int)gewinn + " Euro");
    }
}
