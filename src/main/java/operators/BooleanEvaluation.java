package operators;

@SuppressWarnings("ConstantConditions")
public class BooleanEvaluation {

    public static void main(String[] args) {
        BooleanEvaluation booleanEvaluation = new BooleanEvaluation();
        booleanEvaluation.test();
    }

    public boolean isGreaterThan(int a) {
        System.out.println("isGreaterThan");
        return false;
    }

    public void test() {

        boolean b = true;

        if (b ^ isGreaterThan(5)) {
            System.out.println("done");
        }

    }
}
