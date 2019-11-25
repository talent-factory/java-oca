package ch05;

public class This {

    public static void main(String[] args) {
        System.out.println();

        Demo inst = new Demo();
        System.out.println(" Instanz inst = " + inst);
        inst.this_wert();
    }

    private static class Demo {
        void this_wert() {
            System.out.println(" this hat den Wert : " + this);
        }
    }
}
