package book.dirk_louis.ch05;

public class Instanzenzaehler {

    static void erzeugeInstanzen() {
        // Erzeugen von drei Instanzen und Anzeigen ihrer Eigenschaften
        IchZaehlMich instanz_1 = new IchZaehlMich();
        System.out.println("Instanz 1 - ID: " + instanz_1.getId());
        
        IchZaehlMich instanz_2 = new IchZaehlMich();
        System.out.println("Instanz 2 - ID: " + instanz_2.getId());
        
        IchZaehlMich instanz_3 = new IchZaehlMich();
        System.out.println("Instanz 3 - ID: " + instanz_3.getId());
        
        // Gesamtzahl der Instanzen anzeigen
        System.out.println("Gesamtzahl der Instanzen: " + IchZaehlMich.getAnzahlInstanzen());
    }

    public static void main(String[] args) {
        System.out.println("\n Instanzen erzeugen: \n");
        erzeugeInstanzen();
    }

}
