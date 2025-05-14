package inout;

public class SecureInput {

    static double getInteger(String prompt) {

        double result = 0;

        while (true) {
            System.out.println(prompt);

            // [ ... ]
            break;

        }

        return result;
    }

    public static void main(String[] args) {

        double a = getInteger("Bitte Länge a: ");
        double b = getInteger("Bitte Länge b: ");
        double c = getInteger("Bitte Länge c: ");

        // Überprüfen, ob die Seiten ein gültiges Dreieck bilden
        if (a + b > c && a + c > b && b + c > a) {
            // Berechnung des Umfangs
            double umfang = a + b + c;
            System.out.println("Umfang des Dreiecks: " + umfang);
            
            // Berechnung der Fläche mit der Heron-Formel
            double s = umfang / 2; // Halbumfang
            double flaeche = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("Fläche des Dreiecks: " + flaeche);
        } else {
            System.out.println("Die angegebenen Längen bilden kein gültiges Dreieck!");
        }
    }
}
