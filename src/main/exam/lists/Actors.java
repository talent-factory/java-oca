package lists;

public class Actors {

    public static void main(String[] args) {
        char[] ca = {0x4e, '\u004e', 78};
        System.out.println((ca[0] == ca[1]) + " " + (ca[0] == ca[2]));
    }
}
