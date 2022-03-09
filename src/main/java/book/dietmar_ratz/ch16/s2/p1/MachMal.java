package book.dietmar_ratz.ch16.s2.p1;

public class MachMal {

    public static void eineSekundeLangGarNichts() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {
        }
    }
}
