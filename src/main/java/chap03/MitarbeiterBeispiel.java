package chap03;

public class MitarbeiterBeispiel {

    public static void main(String[] args) {
           // 2 neue Mitarbeiter instanzieren
           Mitarbeiter billy = new Mitarbeiter("Gates", "Bill", 3000);
           Mitarbeiter stevie = new Mitarbeiter("Jobs", "Steve", 3500);

           // Daten ausgeben
           billy.datenAusgeben();
           stevie.datenAusgeben();

           // Gehalt von a erhöhen
           billy.gehaltErhoehen(500);

           // Kontrolle
           billy.datenAusgeben();
           stevie.datenAusgeben();
       }
}
