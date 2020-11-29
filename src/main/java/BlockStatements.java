public class BlockStatements {

    public static void main(String[] args) {

        int month = IO.readInt("Gib deinen Geburtsmonat ein: ");
        int year = IO.readInt("Gib dein Geburtsjahr ein: ");

        System.out.printf("Anzahl Tage für den Monat %d: ", month);
        // TODO Schaltjahr?
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> System.out.println(31);
            case 2 -> System.out.println(28);
            case 4, 6, 9, 11 -> System.out.println(30);
        }

    }

}
