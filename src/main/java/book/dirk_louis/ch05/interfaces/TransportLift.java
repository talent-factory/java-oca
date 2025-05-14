package book.dirk_louis.ch05.interfaces;

public class TransportLift extends Lift implements Liftsteuerung {

    public static void main(String[] args) {
        // Demonstriere die Verwendung des Lifts
        TransportLift lift = new TransportLift();
        
        // Lift-Operationen durchführen
        System.out.println("Lift-Demonstration:");
        lift.fahreZuDeck(2);
        lift.oeffneTuere();
        System.out.println("Waren werden ein- oder ausgeladen...");
        lift.schliesseTuer();
        lift.fahreZuDeck(1);
    }

    private int aktuellesDeck = 1;
    private boolean tuerOffen = false;
    
    @Override
    public void fahreZuDeck(int deck) {
        if (tuerOffen) {
            System.out.println("Fehler: Tür muss geschlossen sein, bevor der Lift fahren kann.");
            return;
        }
        
        if (deck < 1 || deck > 10) {
            System.out.println("Fehler: Ungültiges Deck. Gültige Decks sind 1-10.");
            return;
        }
        
        System.out.println("Fahre von Deck " + aktuellesDeck + " zu Deck " + deck);
        aktuellesDeck = deck;
        System.out.println("Lift ist jetzt auf Deck " + aktuellesDeck);
    }

    @Override
    public void oeffneTuere() {
        if (tuerOffen) {
            System.out.println("Tür ist bereits offen.");
            return;
        }
        
        System.out.println("Öffne Tür auf Deck " + aktuellesDeck);
        tuerOffen = true;
    }

    @Override
    public void schliesseTuer() {
        if (!tuerOffen) {
            System.out.println("Tür ist bereits geschlossen.");
            return;
        }
        
        System.out.println("Schließe Tür auf Deck " + aktuellesDeck);
        tuerOffen = false;
    }
}
