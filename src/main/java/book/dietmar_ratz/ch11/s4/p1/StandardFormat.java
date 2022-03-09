package book.dietmar_ratz.ch11.s4.p1;

public class StandardFormat {

    public static void main(String[] args) {
        double x = 1e-15;
        for (int i = 1; i <= 15; i++) {
            System.out.println(x);
            x = 111 * x;
        }
    }
}
