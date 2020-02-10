package q2;

public class Q2_04_MyClass {
    public static void main(String[] args) {
        Boolean buy = Boolean.TRUE;
        Boolean sell = Boolean.TRUE;
        System.out.print(buy == sell);
        boolean buyPrim = buy.booleanValue();
        System.out.print(!buyPrim);
        System.out.print(buy && sell);
    }
}
