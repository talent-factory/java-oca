package ch06;

import java.util.Scanner;

public class OddEven {

    public static void main(String[] args) {
        System.out.print("Enter a Number : ");

        Scanner keyboard = new Scanner(System.in);
        var number = keyboard.nextInt();

        System.out.format("Entered Number is an %s Number",
                ((number % 2 == 0) ? "Even" : "Odd"));
    }
}
