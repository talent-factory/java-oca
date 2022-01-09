public class LoopStatements {


    public static void main(String[] args) {

                    // 0  1  2   3   4  5  6   7  8  9 10  11
        int[] array = {2, 4, 7, 12, 45, 2, 3, 55, 3, 4, 5, 47};

        for (int value : array) {
            //System.out.println(value);
            System.out.printf("'%2d' '%4d'\n", value, value);
        }

    }

}
