package exercise.ch06;

public class ReverseNumber {
    public static void main(String[] args) {
        int num, reverse = 0;
        System.out.print("Enter a Number : ");

        // Eingabe über Scanner einlesen
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        num = scanner.nextInt();
        scanner.close();
        
        // Zahl umkehren
        int originalNum = num;
        while (num != 0) {
            int digit = num % 10; // Letzte Ziffer extrahieren
            reverse = reverse * 10 + digit; // Zur umgekehrten Zahl hinzufügen
            num /= 10; // Letzte Ziffer entfernen
        }
        
        System.out.println("Ursprüngliche Zahl: " + originalNum);
        System.out.println("Reverse of Entered Number: " + reverse);
    }
}
