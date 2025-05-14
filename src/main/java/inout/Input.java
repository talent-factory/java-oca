package inout;

import java.util.Scanner;

public class Input {

    static Scanner console =
            new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Bitte geben Sie eine Zahl ein: ");
        int value = console.nextInt();
        System.out.println("Sie haben die Zahl " + value + " eingegeben.");
        System.out.println("Das Quadrat von " + value + " ist " + (value * value));
    }
}
