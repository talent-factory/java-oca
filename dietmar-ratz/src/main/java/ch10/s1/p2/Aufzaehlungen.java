package ch10.s1.p2;

import ch10.s1.p1.Jahreszeit;

import static ch10.s1.p1.Jahreszeit.HERBST;

@SuppressWarnings("UnnecessaryLocalVariable")
public class Aufzaehlungen {

    public static void main(String[] args) {
        Jahreszeit x = HERBST;
        System.out.println(x);

        for (Jahreszeit jz : Jahreszeit.values())
            System.out.println(jz + " hat den Wert " + jz.ordinal());
    }
}
