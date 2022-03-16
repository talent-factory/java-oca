package book.dietmar_ratz.ch07.s6;

class Hund extends Fuchs {
    Maus m = new Maus();
    Ratte r = new Ratte();

    Hund() {
        System.out.println("Hund");
    }

    public static void main(String[] args) {
        new Hund();
    }
}
